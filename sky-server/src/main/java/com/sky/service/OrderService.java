package com.sky.service;

import com.sky.dto.*;
import com.sky.result.PageResult;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
//用户下单的功能

public interface OrderService {
    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception;

    /**
     * 支付成功，修改订单状态
     * @param outTradeNo
     */
    void paySuccess(String outTradeNo);
    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);
    //用户催的那

    void reminder(Long id);


    /*
    订单历史查询


     */
    PageResult pageQueryUser(int page,int pagesize,Integer status);

    /*
    订单详情查询

     */
    OrderVO details(Long id);

    /*
    用户的订单取消
     */
    void UserCancelById (Long id) throws Exception;

    /*
    再来一旦
     */

    void repetition(Long id);

    /*
    条件搜索订单
     */
    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);


    /*
  订单状态查询
     */
    OrderStatisticsVO statistics();

    /*
    接单
     */
    void confirm (OrdersConfirmDTO ordersConfirmDTO);

    /*
    拒绝单
     */
    void rejection(OrdersRejectionDTO ordersRejectionDTO)throws Exception;


/*
取消订单
 */
    void cancel(OrdersCancelDTO ordersCancelDTO)throws Exception;

/*

派送订单
 */
    void delivery(Long id);


    /*
    完成订单
     */
    void complete(Long id);


}