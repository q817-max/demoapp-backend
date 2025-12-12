package ru.vlsu.kpp.DemoApp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vlsu.kpp.DemoApp.service.Imp.*;
import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.*;
import ru.vlsu.kpp.DemoApp.repository.*;

@Service
public class OrderService implements OrderServiceImp{
    @Autowired
    private OrderRepository orderRepository;    

    public void deleteById(int id){
        orderRepository.deleteById(id);
    }

    public List<OrderCommodity> findAll (HttpSession session, String state){
        Object loginUserIdObj = session.getAttribute("loginUserId");
        int loginUserId = 0; 
        if (loginUserIdObj instanceof Integer) { 
            loginUserId = (Integer) loginUserIdObj;
            if (state.equals("All")) {
                return  (List<OrderCommodity>)orderRepository.findAll(loginUserId);
            }
            else{
                return (List<OrderCommodity>)orderRepository.findByState(loginUserId,state);
            }
        }
        else {
            return (List<OrderCommodity>)orderRepository.findByState(loginUserId,state); 
    }
}
}

