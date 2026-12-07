package com.heytap.health.settings.me.orderManage.util;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public class OrderItemBean {
    private String attach;
    private int bizType;
    private String callbackUrl;
    private long createTime;
    private String discountInfo;
    private String merchantId;
    private String merchantOrderId;
    private int originalPrice;
    private int payChannel;
    private long payEndTime;
    private int payStatus;
    private int price;
    private String productDesc;
    private String productName;
    private String refundEndTime;
    private String refundStartTime;

    public String getAttach() {
        return this.attach;
    }

    public int getBizType() {
        return this.bizType;
    }

    public String getCallbackUrl() {
        return this.callbackUrl;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDiscountInfo() {
        return this.discountInfo;
    }

    public String getMerchantId() {
        return this.merchantId;
    }

    public String getMerchantOrderId() {
        return this.merchantOrderId;
    }

    public int getOriginalPrice() {
        return this.originalPrice;
    }

    public int getPayChannel() {
        return this.payChannel;
    }

    public long getPayEndTime() {
        return this.payEndTime;
    }

    public int getPayStatus() {
        return this.payStatus;
    }

    public int getPrice() {
        return this.price;
    }

    public String getProductDesc() {
        return this.productDesc;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getRefundEndTime() {
        return this.refundEndTime;
    }

    public String getRefundStartTime() {
        return this.refundStartTime;
    }

    public void setAttach(String str) {
        this.attach = str;
    }

    public void setBizType(int i) {
        this.bizType = i;
    }

    public void setCallbackUrl(String str) {
        this.callbackUrl = str;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setDiscountInfo(String str) {
        this.discountInfo = str;
    }

    public void setMerchantId(String str) {
        this.merchantId = str;
    }

    public void setMerchantOrderId(String str) {
        this.merchantOrderId = str;
    }

    public void setOriginalPrice(int i) {
        this.originalPrice = i;
    }

    public void setPayChannel(int i) {
        this.payChannel = i;
    }

    public void setPayEndTime(long j) {
        this.payEndTime = j;
    }

    public void setPayStatus(int i) {
        this.payStatus = i;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public void setProductDesc(String str) {
        this.productDesc = str;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setRefundEndTime(String str) {
        this.refundEndTime = str;
    }

    public void setRefundStartTime(String str) {
        this.refundStartTime = str;
    }
}
