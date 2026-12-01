package dev.sumana.smartcommerce.order.service.impl;
import dev.sumana.smartcommerce.order.dto.CheckoutRequest;
import dev.sumana.smartcommerce.order.entity.CustomerOrder;
import dev.sumana.smartcommerce.order.repository.CustomerOrderRepository;
import dev.sumana.smartcommerce.order.service.CheckoutService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
@Service
public class CheckoutServiceImpl implements CheckoutService {
 private final dev.sumana.smartcommerce.order.service.OrderEventService events;private final CustomerOrderRepository repository;private final RestClient client;private final String inventoryUrl;private final String paymentUrl;
 public CheckoutServiceImpl(CustomerOrderRepository repository,dev.sumana.smartcommerce.order.service.OrderEventService events,RestClient client,@Value("${services.inventory.url:http://localhost:8082}") String inventoryUrl,@Value("${services.payment.url:http://localhost:8085}") String paymentUrl){this.repository=repository;this.events=events;this.client=client;this.inventoryUrl=inventoryUrl;this.paymentUrl=paymentUrl;}
 public CustomerOrder checkout(CheckoutRequest request){
  var prior=repository.findByCheckoutKey(request.checkoutKey());
  if(prior.isPresent()){
   var p=prior.get();
   if(!p.getCustomerId().equals(request.customerId())||!p.getSku().equals(request.sku())||!p.getQuantity().equals(request.quantity()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Checkout key already used");
   return p;
  }
  var order=new CustomerOrder();order.setCustomerId(request.customerId());order.setSku(request.sku());order.setQuantity(request.quantity());order.setCheckoutKey(request.checkoutKey());order.setStatus("PENDING");
  order=repository.save(order);
  String reference="order-"+order.getId();
  try{
   client.post().uri(inventoryUrl+"/api/v1/reservations").body(Map.of("sku",request.sku(),"quantity",request.quantity(),"referenceId",reference)).retrieve().toBodilessEntity();
  }catch(Exception e){order.setStatus("REJECTED_STOCK");repository.save(order);events.record(order);throw new ResponseStatusException(HttpStatus.CONFLICT,"Stock reservation failed",e);}
  try{
   client.post().uri(paymentUrl+"/api/v1/checkout-payments").body(Map.of("orderId",order.getId(),"amount",request.amount(),"idempotencyKey",request.checkoutKey())).retrieve().toBodilessEntity();
   order.setStatus("CONFIRMED");
  }catch(Exception e){
   order.setStatus("PAYMENT_FAILED");
   try{client.post().uri(inventoryUrl+"/api/v1/reservations/"+reference+"/release").retrieve().toBodilessEntity();}
   catch(Exception releaseFailure){order.setStatus("COMPENSATION_REQUIRED");}
  }
  order=repository.save(order);events.record(order);return order;
 }
}
