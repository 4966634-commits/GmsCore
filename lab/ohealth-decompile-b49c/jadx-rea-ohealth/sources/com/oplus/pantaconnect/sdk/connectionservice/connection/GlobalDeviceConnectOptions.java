package com.oplus.pantaconnect.sdk.connectionservice.connection;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.oplus.pantaconnect.connection.GlobalDeviceConnectParams;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import com.oplus.pantaconnect.sdk.connection.ConnectionTypeKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0012\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectOptions;", "", "connectionType", "Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "channelType", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ChannelType;", DBAssessmentRecord.EXTRA, "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/OptionExtensionArgs;", "directDecision", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DirectDecision;", "(Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ChannelType;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/OptionExtensionArgs;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DirectDecision;)V", "getChannelType", "()Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ChannelType;", "getConnectionType", "()Lcom/oplus/pantaconnect/sdk/connection/ConnectionType;", "getDirectDecision", "()Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DirectDecision;", "getExtra", "()Lcom/oplus/pantaconnect/sdk/connectionservice/connection/OptionExtensionArgs;", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toByteArray", "", "toParams", "Lcom/oplus/pantaconnect/connection/GlobalDeviceConnectParams;", "displayDevice", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "toString", "", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class GlobalDeviceConnectOptions {

    @Nullable
    private final ChannelType channelType;

    @NotNull
    private final ConnectionType connectionType;

    @Nullable
    private final DirectDecision directDecision;

    @Nullable
    private final OptionExtensionArgs extra;

    @JvmOverloads
    public GlobalDeviceConnectOptions(@NotNull ConnectionType connectionType) {
        this(connectionType, null, null, null, 14, null);
    }

    public static /* synthetic */ GlobalDeviceConnectOptions copy$default(GlobalDeviceConnectOptions globalDeviceConnectOptions, ConnectionType connectionType, ChannelType channelType, OptionExtensionArgs optionExtensionArgs, DirectDecision directDecision, int i, Object obj) {
        if ((i & 1) != 0) {
            connectionType = globalDeviceConnectOptions.connectionType;
        }
        if ((i & 2) != 0) {
            channelType = globalDeviceConnectOptions.channelType;
        }
        if ((i & 4) != 0) {
            optionExtensionArgs = globalDeviceConnectOptions.extra;
        }
        if ((i & 8) != 0) {
            directDecision = globalDeviceConnectOptions.directDecision;
        }
        return globalDeviceConnectOptions.copy(connectionType, channelType, optionExtensionArgs, directDecision);
    }

    public static /* synthetic */ GlobalDeviceConnectParams toParams$default(GlobalDeviceConnectOptions globalDeviceConnectOptions, DisplayDevice displayDevice, int i, Object obj) {
        if ((i & 1) != 0) {
            displayDevice = null;
        }
        return globalDeviceConnectOptions.toParams(displayDevice);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ConnectionType getConnectionType() {
        return this.connectionType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final ChannelType getChannelType() {
        return this.channelType;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final OptionExtensionArgs getExtra() {
        return this.extra;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final DirectDecision getDirectDecision() {
        return this.directDecision;
    }

    @NotNull
    public final GlobalDeviceConnectOptions copy(@NotNull ConnectionType connectionType, @Nullable ChannelType channelType, @Nullable OptionExtensionArgs extra, @Nullable DirectDecision directDecision) {
        return new GlobalDeviceConnectOptions(connectionType, channelType, extra, directDecision);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GlobalDeviceConnectOptions)) {
            return false;
        }
        GlobalDeviceConnectOptions globalDeviceConnectOptions = (GlobalDeviceConnectOptions) other;
        return this.connectionType == globalDeviceConnectOptions.connectionType && this.channelType == globalDeviceConnectOptions.channelType && Intrinsics.areEqual(this.extra, globalDeviceConnectOptions.extra) && Intrinsics.areEqual(this.directDecision, globalDeviceConnectOptions.directDecision);
    }

    @Nullable
    public final ChannelType getChannelType() {
        return this.channelType;
    }

    @NotNull
    public final ConnectionType getConnectionType() {
        return this.connectionType;
    }

    @Nullable
    public final DirectDecision getDirectDecision() {
        return this.directDecision;
    }

    @Nullable
    public final OptionExtensionArgs getExtra() {
        return this.extra;
    }

    public int hashCode() {
        int iHashCode = this.connectionType.hashCode() * 31;
        ChannelType channelType = this.channelType;
        int iHashCode2 = (iHashCode + (channelType == null ? 0 : channelType.hashCode())) * 31;
        OptionExtensionArgs optionExtensionArgs = this.extra;
        int iHashCode3 = (iHashCode2 + (optionExtensionArgs == null ? 0 : optionExtensionArgs.hashCode())) * 31;
        DirectDecision directDecision = this.directDecision;
        return iHashCode3 + (directDecision != null ? directDecision.hashCode() : 0);
    }

    @NotNull
    public final byte[] toByteArray() {
        return toParams$default(this, null, 1, null).toByteArray();
    }

    @NotNull
    public final GlobalDeviceConnectParams toParams(@Nullable DisplayDevice displayDevice) {
        OptionExtensionArgs optionExtensionArgs = this.extra;
        if (optionExtensionArgs == null) {
            optionExtensionArgs = new OptionExtensionArgs(null, null, null, 7, null);
        }
        DirectDecision directDecision = this.directDecision;
        GlobalDeviceConnectParams.Builder connectType = GlobalDeviceConnectParams.newBuilder().setDisplayDevice(displayDevice != null ? displayDevice.toByteString() : null).setConnectType(ConnectionTypeKt.toConnectType(this.connectionType).getNumber());
        ChannelType channelType = this.channelType;
        if (channelType == null) {
            channelType = ChannelType.CHANNEL_TYPE_LOGICAL;
        }
        GlobalDeviceConnectParams.Builder channelType2 = connectType.setChannelType(channelType.getType());
        channelType2.setExtra(OptionExtensionArgsKt.toParams(optionExtensionArgs));
        if (directDecision != null) {
            channelType2.setDirectDecision(DirectDecisionKt.toParams(directDecision));
        }
        return channelType2.build();
    }

    @NotNull
    public String toString() {
        return "GlobalDeviceConnectOptions(connectionType=" + this.connectionType + ", channelType=" + this.channelType + ", extra=" + this.extra + ", directDecision=" + this.directDecision + ')';
    }

    @JvmOverloads
    public GlobalDeviceConnectOptions(@NotNull ConnectionType connectionType, @Nullable ChannelType channelType) {
        this(connectionType, channelType, null, null, 12, null);
    }

    @JvmOverloads
    public GlobalDeviceConnectOptions(@NotNull ConnectionType connectionType, @Nullable ChannelType channelType, @Nullable OptionExtensionArgs optionExtensionArgs) {
        this(connectionType, channelType, optionExtensionArgs, null, 8, null);
    }

    @JvmOverloads
    public GlobalDeviceConnectOptions(@NotNull ConnectionType connectionType, @Nullable ChannelType channelType, @Nullable OptionExtensionArgs optionExtensionArgs, @Nullable DirectDecision directDecision) {
        this.connectionType = connectionType;
        this.channelType = channelType;
        this.extra = optionExtensionArgs;
        this.directDecision = directDecision;
    }

    public /* synthetic */ GlobalDeviceConnectOptions(ConnectionType connectionType, ChannelType channelType, OptionExtensionArgs optionExtensionArgs, DirectDecision directDecision, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectionType, (i & 2) != 0 ? ChannelType.CHANNEL_TYPE_LOGICAL : channelType, (i & 4) != 0 ? null : optionExtensionArgs, (i & 8) != 0 ? null : directDecision);
    }
}
