package com.google.common.util.concurrent;

/* loaded from: classes4.dex */
final class ServiceManager$FailedService extends Throwable {
    public ServiceManager$FailedService(Service service) {
        super(service.toString(), service.a(), false, false);
    }
}
