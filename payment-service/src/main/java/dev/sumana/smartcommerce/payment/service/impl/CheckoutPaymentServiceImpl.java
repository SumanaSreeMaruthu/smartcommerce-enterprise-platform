package dev.sumana.smartcommerce.payment.service.impl;
import dev.sumana.smartcommerce.payment.dto.ChargeRequest;
import dev.sumana.smartcommerce.payment.entity.Payment;
import dev.sumana.smartcommerce.payment.repository.PaymentRepository;
import dev.sumana.smartcommerce.payment.service.CheckoutPaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service @Transactional
public class CheckoutPaymentServiceImpl implements CheckoutPaymentService {
 private final PaymentRepository repository;
 public CheckoutPaymentServiceImpl(PaymentRepository repository){this.repository=repository;}
 public Payment charge(ChargeRequest request){
  var existing=repository.findByIdempotencyKey(request.idempotencyKey());
  if(existing.isPresent()){
   var p=existing.get();
   if(!p.getOrderId().equals(request.orderId())||p.getAmount().compareTo(request.amount())!=0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Idempotency key reused with different charge");
   return p;
  }
  var p=new Payment();p.setOrderId(request.orderId());p.setAmount(request.amount());p.setIdempotencyKey(request.idempotencyKey());p.setStatus("APPROVED_SIMULATED");
  return repository.save(p);
 }
}
