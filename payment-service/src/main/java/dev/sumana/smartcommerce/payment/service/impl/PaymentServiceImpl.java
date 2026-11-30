package dev.sumana.smartcommerce.payment.service.impl;
import dev.sumana.smartcommerce.payment.service.PaymentService;
import dev.sumana.smartcommerce.payment.entity.Payment;
import dev.sumana.smartcommerce.payment.dto.PaymentRequest;
import dev.sumana.smartcommerce.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
@Service @Transactional
public class PaymentServiceImpl implements PaymentService {
 private final PaymentRepository repository;
 public PaymentServiceImpl(PaymentRepository repository){this.repository=repository;}
 @Transactional(readOnly=true) public List<Payment> list(){return repository.findAll();}
 @Transactional(readOnly=true) public Payment get(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found"));}
 public Payment create(PaymentRequest request){Payment item=new Payment();
 item.setOrderId(request.orderId());
 item.setAmount(request.amount());
 item.setStatus(request.status());
 item.setIdempotencyKey(request.idempotencyKey());
 return repository.save(item);}
 public void delete(Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Payment not found");repository.deleteById(id);}
}
