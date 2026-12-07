package com.heytap.health.rpc.host;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.RpcMsg;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/rpc/host/b;", "", "", "code", "Lcom/heytap/health/rpc/RpcMsg;", "rspMsg", "<init>", "(ILcom/heytap/health/rpc/RpcMsg;)V", "", "c", "()Z", "d", "b", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getCode", "setCode", "(I)V", "Lcom/heytap/health/rpc/RpcMsg;", "()Lcom/heytap/health/rpc/RpcMsg;", "setRspMsg", "(Lcom/heytap/health/rpc/RpcMsg;)V", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.rpc.host.b, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class RespMsgResult {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int code;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public RpcMsg rspMsg;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/rpc/host/b$a;", "", "<init>", "()V", "Lcom/heytap/health/rpc/host/b;", "c", "()Lcom/heytap/health/rpc/host/b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/rpc/RpcMsg;", "respMsg", "b", "(Lcom/heytap/health/rpc/RpcMsg;)Lcom/heytap/health/rpc/host/b;", "", "RESULT_SUCCESS", "I", "RESULT_FAIL", "RESULT_TIMEOUT", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.rpc.host.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RespMsgResult a() {
            return new RespMsgResult(1, null);
        }

        @NotNull
        public final RespMsgResult b(@NotNull RpcMsg respMsg) {
            Intrinsics.checkNotNullParameter(respMsg, "respMsg");
            return new RespMsgResult(0, respMsg);
        }

        @NotNull
        public final RespMsgResult c() {
            return new RespMsgResult(2, null);
        }

        public Companion() {
        }
    }

    public RespMsgResult(int i, @Nullable RpcMsg rpcMsg) {
        this.code = i;
        this.rspMsg = rpcMsg;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final RpcMsg getRspMsg() {
        return this.rspMsg;
    }

    public final boolean b() {
        return this.code == 1;
    }

    public final boolean c() {
        return this.code == 0;
    }

    public final boolean d() {
        return this.code == 2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RespMsgResult)) {
            return false;
        }
        RespMsgResult respMsgResult = (RespMsgResult) other;
        return this.code == respMsgResult.code && Intrinsics.areEqual(this.rspMsg, respMsgResult.rspMsg);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.code) * 31;
        RpcMsg rpcMsg = this.rspMsg;
        return iHashCode + (rpcMsg == null ? 0 : rpcMsg.hashCode());
    }

    @NotNull
    public String toString() {
        return "RespMsgResult(code=" + this.code + ", rspMsg=" + this.rspMsg + ")";
    }
}
