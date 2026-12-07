package com.oppo.bluetooth.btnet.bluetoothproxyserver;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxyConstant;", "", "<init>", "()V", "Companion", "device_btnet_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class McuHttpProxyConstant {
    public static final int HTTP_ERROR_BUSY = 6;
    public static final int HTTP_ERROR_IO = 5;
    public static final int HTTP_ERROR_NO_NETWORK = 1;
    public static final int HTTP_ERROR_NO_PERMISSION = 2;
    public static final int HTTP_REQUEST_DATA_ERROR = 3;
    public static final int HTTP_REQUEST_TIMEOUT = 4;
    public static final int HTTP_RESULT_OK = 200;
    public static final int HTTP_TYPE_CONNECT = 6;
    public static final int HTTP_TYPE_DELETE = 5;
    public static final int HTTP_TYPE_GET = 1;
    public static final int HTTP_TYPE_HEAD = 3;
    public static final int HTTP_TYPE_OPTIONS = 7;
    public static final int HTTP_TYPE_PATCH = 9;
    public static final int HTTP_TYPE_POST = 2;
    public static final int HTTP_TYPE_PUT = 4;
    public static final int HTTP_TYPE_TRACE = 8;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int SERVICE_ID_MCU_NETWORK = 101;
    private static final int CMD_MCU_HTTP_PROXY = 20;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/oppo/bluetooth/btnet/bluetoothproxyserver/McuHttpProxyConstant$Companion;", "", "<init>", "()V", "SERVICE_ID_MCU_NETWORK", "", "getSERVICE_ID_MCU_NETWORK", "()I", "CMD_MCU_HTTP_PROXY", "getCMD_MCU_HTTP_PROXY", "HTTP_RESULT_OK", "HTTP_ERROR_NO_NETWORK", "HTTP_ERROR_NO_PERMISSION", "HTTP_REQUEST_DATA_ERROR", "HTTP_REQUEST_TIMEOUT", "HTTP_ERROR_IO", "HTTP_ERROR_BUSY", "HTTP_TYPE_GET", "HTTP_TYPE_POST", "HTTP_TYPE_HEAD", "HTTP_TYPE_PUT", "HTTP_TYPE_DELETE", "HTTP_TYPE_CONNECT", "HTTP_TYPE_OPTIONS", "HTTP_TYPE_TRACE", "HTTP_TYPE_PATCH", "device_btnet_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getCMD_MCU_HTTP_PROXY() {
            return McuHttpProxyConstant.CMD_MCU_HTTP_PROXY;
        }

        public final int getSERVICE_ID_MCU_NETWORK() {
            return McuHttpProxyConstant.SERVICE_ID_MCU_NETWORK;
        }

        private Companion() {
        }
    }
}
