package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00192\u00020\u0001:\u000e\u001a\u001b\u001c\u0011\u001d\u0019\u0014\u001e\u001f !\"#\u0013B'\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018\u0082\u0001\r$%&'()*+,-./0¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/mvc;", "", "", "status", "preState", "", "singleDispatch", "<init>", "(ILcom/oplus/aiunit/vision/mvc;Z)V", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Lcom/oplus/aiunit/vision/mvc;", "()Lcom/oplus/aiunit/vision/mvc;", "Z", "()Z", "d", "k", "f", "e", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "Lcom/oplus/aiunit/vision/mvc$a;", "Lcom/oplus/aiunit/vision/mvc$b;", "Lcom/oplus/aiunit/vision/mvc$d;", "Lcom/oplus/aiunit/vision/mvc$e;", "Lcom/oplus/aiunit/vision/mvc$f;", "Lcom/oplus/aiunit/vision/mvc$g;", "Lcom/oplus/aiunit/vision/mvc$h;", "Lcom/oplus/aiunit/vision/mvc$i;", "Lcom/oplus/aiunit/vision/mvc$j;", "Lcom/oplus/aiunit/vision/mvc$k;", "Lcom/oplus/aiunit/vision/mvc$l;", "Lcom/oplus/aiunit/vision/mvc$m;", "Lcom/oplus/aiunit/vision/mvc$n;", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes12.dex */
public abstract class mvc {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int status;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final mvc preState;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean singleDispatch;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$a;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends mvc {

        @NotNull
        public static final a e = new a();

        public a() {
            super(3, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$b;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends mvc {

        @NotNull
        public static final b e = new b();

        public b() {
            super(6, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$c;", "", "<init>", "()V", "", "status", "Lcom/oplus/aiunit/vision/mvc;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/mvc;", "", "b", "(Lcom/oplus/aiunit/vision/mvc;)Ljava/lang/String;", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.mvc$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final mvc a(int status) {
            f fVar = f.e;
            if (status == fVar.getStatus()) {
                return fVar;
            }
            e eVar = e.e;
            if (status == eVar.getStatus()) {
                return eVar;
            }
            a aVar = a.e;
            if (status == aVar.getStatus()) {
                return aVar;
            }
            g gVar = g.e;
            if (status == gVar.getStatus()) {
                return gVar;
            }
            h hVar = h.e;
            if (status == hVar.getStatus()) {
                return hVar;
            }
            j jVar = j.e;
            if (status == jVar.getStatus()) {
                return jVar;
            }
            d dVar = d.e;
            if (status == dVar.getStatus()) {
                return dVar;
            }
            b bVar = b.e;
            if (status == bVar.getStatus()) {
                return bVar;
            }
            i iVar = i.e;
            if (status == iVar.getStatus()) {
                return iVar;
            }
            l lVar = l.e;
            if (status == lVar.getStatus()) {
                return lVar;
            }
            m mVar = m.e;
            if (status == mVar.getStatus()) {
                return mVar;
            }
            n nVar = n.e;
            return status == nVar.getStatus() ? nVar : k.e;
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull mvc status) {
            Intrinsics.checkNotNullParameter(status, "status");
            f fVar = f.e;
            if (Intrinsics.areEqual(status, fVar)) {
                return "NodeDis(" + fVar.getStatus() + ")";
            }
            e eVar = e.e;
            if (Intrinsics.areEqual(status, eVar)) {
                return "NodeConn(" + eVar.getStatus() + ")";
            }
            a aVar = a.e;
            if (Intrinsics.areEqual(status, aVar)) {
                return "BondConn(" + aVar.getStatus() + ")";
            }
            g gVar = g.e;
            if (Intrinsics.areEqual(status, gVar)) {
                return "NodePreConn(" + gVar.getStatus() + ")";
            }
            h hVar = h.e;
            if (Intrinsics.areEqual(status, hVar)) {
                return "NodePreDis(" + hVar.getStatus() + ")";
            }
            j jVar = j.e;
            if (Intrinsics.areEqual(status, jVar)) {
                return "UnBond(" + jVar.getStatus() + ")";
            }
            d dVar = d.e;
            if (Intrinsics.areEqual(status, dVar)) {
                return "MigrateConn(" + dVar.getStatus() + ")";
            }
            b bVar = b.e;
            if (Intrinsics.areEqual(status, bVar)) {
                return "ClouldBoundSuccess(" + bVar.getStatus() + ")";
            }
            i iVar = i.e;
            if (Intrinsics.areEqual(status, iVar)) {
                return "OafDisabled(" + iVar.getStatus() + ")";
            }
            l lVar = l.e;
            if (Intrinsics.areEqual(status, lVar)) {
                return "WearOSBtConn(" + lVar.getStatus() + ")";
            }
            m mVar = m.e;
            if (Intrinsics.areEqual(status, mVar)) {
                return "WearOSCloudConn(" + mVar.getStatus() + ")";
            }
            n nVar = n.e;
            if (Intrinsics.areEqual(status, nVar)) {
                return "WearOSDis(" + nVar.getStatus() + ")";
            }
            return "UnKnown(" + k.e.getStatus() + ")";
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$d;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends mvc {

        @NotNull
        public static final d e = new d();

        public d() {
            super(5, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$e;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends mvc {

        @NotNull
        public static final e e = new e();

        public e() {
            super(2, g.e, false, 4, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$f;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends mvc {

        @NotNull
        public static final f e = new f();

        public f() {
            super(1, h.e, false, 4, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$g;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends mvc {

        @NotNull
        public static final g e = new g();

        public g() {
            super(100, null, true, 2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$h;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h extends mvc {

        @NotNull
        public static final h e = new h();

        public h() {
            super(101, null, true, 2, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$i;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i extends mvc {

        @NotNull
        public static final i e = new i();

        public i() {
            super(7, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$j;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class j extends mvc {

        @NotNull
        public static final j e = new j();

        public j() {
            super(4, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$k;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k extends mvc {

        @NotNull
        public static final k e = new k();

        public k() {
            super(0, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$l;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class l extends mvc {

        @NotNull
        public static final l e = new l();

        public l() {
            super(8, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$m;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class m extends mvc {

        @NotNull
        public static final m e = new m();

        public m() {
            super(9, null, false, 6, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/mvc$n;", "Lcom/oplus/aiunit/vision/mvc;", "<init>", "()V", "wearableservicesdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class n extends mvc {

        @NotNull
        public static final n e = new n();

        public n() {
            super(10, null, false, 6, null);
        }
    }

    public /* synthetic */ mvc(int i2, mvc mvcVar, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, mvcVar, z);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final mvc getPreState() {
        return this.preState;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getSingleDispatch() {
        return this.singleDispatch;
    }

    /* renamed from: c, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.oplus.wearable.linkservice.sdk.nodestatus.NodeStatus");
        return this.status == ((mvc) other).status;
    }

    public int hashCode() {
        return this.status;
    }

    @NotNull
    public String toString() {
        return INSTANCE.b(this);
    }

    public mvc(int i2, mvc mvcVar, boolean z) {
        this.status = i2;
        this.preState = mvcVar;
        this.singleDispatch = z;
    }

    public /* synthetic */ mvc(int i2, mvc mvcVar, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : mvcVar, (i3 & 4) != 0 ? false : z, null);
    }
}
