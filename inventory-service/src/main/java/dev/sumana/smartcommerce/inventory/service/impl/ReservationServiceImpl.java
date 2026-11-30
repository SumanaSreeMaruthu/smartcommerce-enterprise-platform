package dev.sumana.smartcommerce.inventory.service.impl;
import dev.sumana.smartcommerce.inventory.dto.*;
import dev.sumana.smartcommerce.inventory.entity.StockReservation;
import dev.sumana.smartcommerce.inventory.repository.*;
import dev.sumana.smartcommerce.inventory.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service @Transactional
public class ReservationServiceImpl implements ReservationService {
 private final StockItemRepository stock; private final StockReservationRepository reservations;
 public ReservationServiceImpl(StockItemRepository stock,StockReservationRepository reservations){this.stock=stock;this.reservations=reservations;}
 public ReservationResponse reserve(ReservationRequest request){
  var existing=reservations.findByReferenceId(request.referenceId());
  if(existing.isPresent()){
   var r=existing.get();
   if(!r.getSku().equals(request.sku())||r.getQuantity()!=request.quantity())throw new ResponseStatusException(HttpStatus.CONFLICT,"Reservation reference already used");
   if(!r.getStatus().equals("RESERVED"))throw new ResponseStatusException(HttpStatus.CONFLICT,"Reservation was released");
   return response(r);
  }
  if(stock.reserve(request.sku(),request.quantity())!=1)throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock or unknown SKU");
  var r=new StockReservation();r.setSku(request.sku());r.setQuantity(request.quantity());r.setReferenceId(request.referenceId());r.setStatus("RESERVED");
  return response(reservations.save(r));
 }
 public ReservationResponse release(String referenceId){
  var r=reservations.findByReferenceId(referenceId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Reservation not found"));
  if(r.getStatus().equals("RELEASED"))return response(r);
  if(stock.release(r.getSku(),r.getQuantity())!=1)throw new ResponseStatusException(HttpStatus.CONFLICT,"Stock state inconsistent");
  r.setStatus("RELEASED");return response(reservations.save(r));
 }
 private ReservationResponse response(StockReservation r){return new ReservationResponse(r.getId(),r.getSku(),r.getQuantity(),r.getReferenceId(),r.getStatus());}
}
