package com.oplus.pantaconnect.sdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/pantaconnect/sdk/RequestScope;", "", "scopeName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getScopeName", "()Ljava/lang/String;", "CONNECTION", "DISCOVERY", "UI", "TRANSPORT", "DEVICE_MANAGER", "DATA_BUS", "NETWORK_MANAGER", "MATTER", "SHARE", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class RequestScope {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RequestScope[] $VALUES;

    @NotNull
    private final String scopeName;
    public static final RequestScope CONNECTION = new RequestScope("CONNECTION", 0, "Connection");
    public static final RequestScope DISCOVERY = new RequestScope("DISCOVERY", 1, "Discovery");
    public static final RequestScope UI = new RequestScope("UI", 2, "Ui");
    public static final RequestScope TRANSPORT = new RequestScope("TRANSPORT", 3, "Transport");
    public static final RequestScope DEVICE_MANAGER = new RequestScope("DEVICE_MANAGER", 4, "DeviceManager");
    public static final RequestScope DATA_BUS = new RequestScope("DATA_BUS", 5, "DataBus");
    public static final RequestScope NETWORK_MANAGER = new RequestScope("NETWORK_MANAGER", 6, "NetworkMgr");
    public static final RequestScope MATTER = new RequestScope("MATTER", 7, "Matter");
    public static final RequestScope SHARE = new RequestScope("SHARE", 8, "Share");

    private static final /* synthetic */ RequestScope[] $values() {
        return new RequestScope[]{CONNECTION, DISCOVERY, UI, TRANSPORT, DEVICE_MANAGER, DATA_BUS, NETWORK_MANAGER, MATTER, SHARE};
    }

    static {
        RequestScope[] requestScopeArr$values = $values();
        $VALUES = requestScopeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requestScopeArr$values);
    }

    private RequestScope(String str, int i, String str2) {
        this.scopeName = str2;
    }

    @NotNull
    public static EnumEntries<RequestScope> getEntries() {
        return $ENTRIES;
    }

    public static RequestScope valueOf(String str) {
        return (RequestScope) Enum.valueOf(RequestScope.class, str);
    }

    public static RequestScope[] values() {
        return (RequestScope[]) $VALUES.clone();
    }

    @NotNull
    public final String getScopeName() {
        return this.scopeName;
    }
}
