package com.zshop.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 返回状态码枚举
 *
 * @author ZShop
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    /**
     * 成功
     */
    SUCCESS(200, "操作成功"),

    /**
     * 失败
     */
    ERROR(500, "操作失败"),

    /**
     * 未认证
     */
    UNAUTHORIZED(401, "未认证，请先登录"),

    /**
     * 无权限
     */
    FORBIDDEN(403, "权限不足"),

    /**
     * 未找到
     */
    NOT_FOUND(404, "资源未找到"),

    /**
     * 参数错误
     */
    BAD_REQUEST(400, "参数错误"),

    /**
     * 用户名或密码错误
     */
    USERNAME_OR_PASSWORD_ERROR(40001, "用户名或密码错误"),

    /**
     * 用户已存在
     */
    USER_ALREADY_EXISTS(40002, "用户已存在"),

    /**
     * 库存不足
     */
    INSUFFICIENT_STOCK(50001, "库存不足"),

    /**
     * 订单不存在
     */
    ORDER_NOT_FOUND(50002, "订单不存在"),

    /**
     * 商品不存在
     */
    PRODUCT_NOT_FOUND(50003, "商品不存在"),

    /**
     * 支付失败
     */
    PAYMENT_FAILED(50004, "支付失败");

    private final Integer code;
    private final String message;
}

