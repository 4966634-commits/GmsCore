package com.heytap.health.rpc;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u0000 )2\u00020\u0001:\u0001*B5\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u0006\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u001bR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/heytap/health/rpc/RpcMsg;", "Landroid/os/Parcelable;", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "", "isRespMsg", "msgId", "", "data", "<init>", "(IIZI[B)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "I", "getSid", "setSid", "(I)V", "getCid", "setCid", "Z", "()Z", "setRespMsg", "(Z)V", "getMsgId", "setMsgId", "[B", "getData", "()[B", "setData", "([B)V", "CREATOR", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class RpcMsg implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final AtomicInteger atomicInt = new AtomicInteger(1);
    private int cid;

    @Nullable
    private byte[] data;
    private boolean isRespMsg;
    private int msgId;
    private int sid;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/rpc/RpcMsg$a;", "Landroid/os/Parcelable$Creator;", "Lcom/heytap/health/rpc/RpcMsg;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Parcel;)Lcom/heytap/health/rpc/RpcMsg;", "", "size", "", "f", "(I)[Lcom/heytap/health/rpc/RpcMsg;", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "", "data", "b", "(II[B)Lcom/heytap/health/rpc/RpcMsg;", "respId", "d", "(III[B)Lcom/heytap/health/rpc/RpcMsg;", "e", "()I", "Ljava/util/concurrent/atomic/AtomicInteger;", "atomicInt", "Ljava/util/concurrent/atomic/AtomicInteger;", "lib_rpc_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.rpc.RpcMsg$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<RpcMsg> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RpcMsg c(Companion companion, int i, int i2, byte[] bArr, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                bArr = null;
            }
            return companion.b(i, i2, bArr);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RpcMsg createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RpcMsg(parcel);
        }

        @NotNull
        public final RpcMsg b(int sid, int cid, @Nullable byte[] data) {
            return new RpcMsg(sid, cid, false, e(), data, null);
        }

        @NotNull
        public final RpcMsg d(int sid, int cid, int respId, @Nullable byte[] data) {
            return new RpcMsg(sid, cid, true, respId, data, null);
        }

        public final int e() {
            if (RpcMsg.atomicInt.get() == Integer.MAX_VALUE) {
                RpcMsg.atomicInt.set(1);
            }
            return RpcMsg.atomicInt.getAndIncrement();
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public RpcMsg[] newArray(int size) {
            return new RpcMsg[size];
        }

        public Companion() {
        }
    }

    public /* synthetic */ RpcMsg(int i, int i2, boolean z, int i3, byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, z, i3, bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getCid() {
        return this.cid;
    }

    @Nullable
    public final byte[] getData() {
        return this.data;
    }

    public final int getMsgId() {
        return this.msgId;
    }

    public final int getSid() {
        return this.sid;
    }

    /* renamed from: isRespMsg, reason: from getter */
    public final boolean getIsRespMsg() {
        return this.isRespMsg;
    }

    public final void setCid(int i) {
        this.cid = i;
    }

    public final void setData(@Nullable byte[] bArr) {
        this.data = bArr;
    }

    public final void setMsgId(int i) {
        this.msgId = i;
    }

    public final void setRespMsg(boolean z) {
        this.isRespMsg = z;
    }

    public final void setSid(int i) {
        this.sid = i;
    }

    @NotNull
    public String toString() {
        int i = this.sid;
        int i2 = this.cid;
        boolean z = this.isRespMsg;
        int i3 = this.msgId;
        byte[] bArr = this.data;
        return "RpcMsg(sid=" + i + ", cid=" + i2 + ", isResponse=" + z + ", msgId=" + i3 + ", dataSize=" + (bArr != null ? Integer.valueOf(bArr.length) : null) + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.sid);
        parcel.writeInt(this.cid);
        parcel.writeByte(this.isRespMsg ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.msgId);
        parcel.writeByteArray(this.data);
    }

    private RpcMsg(int i, int i2, boolean z, int i3, byte[] bArr) {
        this.sid = i;
        this.cid = i2;
        this.isRespMsg = z;
        this.msgId = i3;
        this.data = bArr;
    }

    public /* synthetic */ RpcMsg(int i, int i2, boolean z, int i3, byte[] bArr, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, z, i3, (i4 & 16) != 0 ? null : bArr);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RpcMsg(@NotNull Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readByte() != 0, parcel.readInt(), parcel.createByteArray());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
