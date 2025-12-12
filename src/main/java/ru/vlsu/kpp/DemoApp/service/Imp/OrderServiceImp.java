package ru.vlsu.kpp.DemoApp.service.Imp;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import ru.vlsu.kpp.DemoApp.model.OrderCommodity;

public interface OrderServiceImp {
    public void deleteById(int id);

    public List<OrderCommodity> findAll (HttpSession session, String state);
}
