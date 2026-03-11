package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.PaymentsDto;

public interface PaymentsService {

    PaymentsDto addPayment(PaymentsDto paymentsDto);

    PaymentsDto updatePayment(PaymentsDto paymentsDto, Integer id);

    PaymentsDto getPaymentById(Integer id);

    List<PaymentsDto> getAllPayments();

    void deletePayment(Integer id);
}