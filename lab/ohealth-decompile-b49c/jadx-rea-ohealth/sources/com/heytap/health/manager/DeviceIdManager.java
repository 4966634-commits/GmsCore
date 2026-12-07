package com.heytap.health.manager;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.manager.DeviceIdManager;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.mr5;
import com.oplus.aiunit.vision.o06;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.tp5;
import com.oplus.aiunit.vision.ur5;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ]\u0010\u0015\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\fJ#\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\u001bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f`\u001cH\u0002¢\u0006\u0004\b \u0010\u001eR\u001c\u0010%\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00040&j\b\u0012\u0004\u0012\u00020\u0004`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(¨\u0006+"}, d2 = {"Lcom/heytap/health/manager/DeviceIdManager;", "", "<init>", "()V", "", "model", "", "c", "(Ljava/lang/String;)V", IDeviceEvent.FLAG_MAC, "imgUrl", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "currentImageUrl", "", "alwaysUpdate", "skuCode", "", "deviceType", "Lkotlin/Function1;", "onUrlUpdated", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/jvm/functions/Function1;)V", "imageUrl", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/HashMap;", "Lcom/heytap/health/manager/DeviceIdManager$DefaultId;", "f", "Lcom/oplus/aiunit/vision/hnh;", "kotlin.jvm.PlatformType", "b", "Lcom/oplus/aiunit/vision/hnh;", "SPManager", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "fetchingSkuId", "DefaultId", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceIdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceIdManager.kt\ncom/heytap/health/manager/DeviceIdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceIdManager {

    @NotNull
    public static final DeviceIdManager a = new DeviceIdManager();

    /* renamed from: b, reason: from kotlin metadata */
    public static final hnh SPManager = hnh.m("device_id");

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final HashSet<String> fetchingSkuId = new HashSet<>();

    @Keep
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/manager/DeviceIdManager$DefaultId;", "", "imageUrl", "", "checkTime", "", "<init>", "(Ljava/lang/String;J)V", "getImageUrl", "()Ljava/lang/String;", "getCheckTime", "()J", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DefaultId {
        private final long checkTime;

        @NotNull
        private final String imageUrl;

        public DefaultId(@NotNull String imageUrl, long j) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            this.imageUrl = imageUrl;
            this.checkTime = j;
        }

        public static /* synthetic */ DefaultId copy$default(DefaultId defaultId, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = defaultId.imageUrl;
            }
            if ((i & 2) != 0) {
                j = defaultId.checkTime;
            }
            return defaultId.copy(str, j);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* renamed from: component2, reason: from getter */
        public final long getCheckTime() {
            return this.checkTime;
        }

        @NotNull
        public final DefaultId copy(@NotNull String imageUrl, long checkTime) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            return new DefaultId(imageUrl, checkTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DefaultId)) {
                return false;
            }
            DefaultId defaultId = (DefaultId) other;
            return Intrinsics.areEqual(this.imageUrl, defaultId.imageUrl) && this.checkTime == defaultId.checkTime;
        }

        public final long getCheckTime() {
            return this.checkTime;
        }

        @NotNull
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public int hashCode() {
            return (this.imageUrl.hashCode() * 31) + Long.hashCode(this.checkTime);
        }

        @NotNull
        public String toString() {
            return "DefaultId(imageUrl=" + this.imageUrl + ", checkTime=" + this.checkTime + ")";
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/manager/DeviceIdManager$a", "Lcom/oplus/aiunit/vision/mr5;", "Lcom/oplus/aiunit/vision/o06;", "result", "", "d", "(Lcom/oplus/aiunit/vision/o06;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceIdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceIdManager.kt\ncom/heytap/health/manager/DeviceIdManager$downloadModelDefaultId$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1#2:219\n*E\n"})
    public static final class a extends mr5<o06> {
        public final /* synthetic */ String a;

        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"com/heytap/health/manager/DeviceIdManager$a$a", "Lcom/oplus/aiunit/vision/syg;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lcom/oplus/aiunit/vision/ikm;", TypedValues.AttributesType.S_TARGET, "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Z)Z", "resource", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/bumptech/glide/load/DataSource;", "dataSource", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/oplus/aiunit/vision/ikm;Lcom/bumptech/glide/load/DataSource;Z)Z", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.manager.DeviceIdManager$a$a, reason: collision with other inner class name */
        public static final class C0361a implements syg<Drawable> {
            public final /* synthetic */ String i;
            public final /* synthetic */ String j;

            public C0361a(String str, String str2) {
                this.i = str;
                this.j = str2;
            }

            @Override // com.oplus.aiunit.vision.syg
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean e(Drawable resource, Object m, ikm<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Intrinsics.checkNotNullParameter(m, "m");
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                gp4.a("DeviceIdManager", "downloadModelDefaultId done " + this.i + " " + this.j);
                DeviceIdManager deviceIdManager = DeviceIdManager.a;
                String str = this.i;
                String str2 = this.j;
                Intrinsics.checkNotNull(str2);
                deviceIdManager.i(str, str2);
                return true;
            }

            @Override // com.oplus.aiunit.vision.syg
            public boolean b(GlideException e, Object model, ikm<Drawable> target, boolean isFirstResource) {
                Intrinsics.checkNotNullParameter(target, "target");
                return true;
            }
        }

        public a(String str) {
            this.a = str;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            super.b(e, errMsg);
            String message = e != null ? e.getMessage() : null;
            gp4.b("DeviceIdManager", "downloadModelDefaultId fail " + message + ",model:" + this.a);
        }

        @Override // com.oplus.aiunit.vision.mr5
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void c(o06 result) {
            Object obj;
            Object next;
            List<o06.a> listB;
            super.c(result);
            if (result == null) {
                gp4.b("DeviceIdManager", "downloadModelDefaultId fail result is null,model:" + this.a);
                return;
            }
            List<o06.b> listB2 = result.b();
            Intrinsics.checkNotNullExpressionValue(listB2, "getSkuList(...)");
            Iterator<T> it = listB2.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((o06.b) next).e()) {
                        break;
                    }
                }
            }
            o06.b bVar = (o06.b) next;
            gp4.a("DeviceIdManager", "find " + this.a + " defaultId " + bVar);
            if (bVar == null || (listB = bVar.b()) == null) {
                return;
            }
            Iterator<T> it2 = listB.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual("picture_id", ((o06.a) next2).a())) {
                    obj = next2;
                    break;
                }
            }
            o06.a aVar = (o06.a) obj;
            if (aVar != null) {
                String str = this.a;
                String strB = aVar.b();
                m3a.b(jf8.a(), strB, 5000, new C0361a(str, strB));
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/manager/DeviceIdManager$b", "Lcom/oplus/aiunit/vision/mr5;", "Lcom/oplus/aiunit/vision/o06;", "result", "", "d", "(Lcom/oplus/aiunit/vision/o06;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceIdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceIdManager.kt\ncom/heytap/health/manager/DeviceIdManager$fetchSkuIdImageIfNeed$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n295#2,2:219\n295#2,2:221\n295#2,2:223\n*S KotlinDebug\n*F\n+ 1 DeviceIdManager.kt\ncom/heytap/health/manager/DeviceIdManager$fetchSkuIdImageIfNeed$2\n*L\n137#1:219,2\n142#1:221,2\n144#1:223,2\n*E\n"})
    public static final class b extends mr5<o06> {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ Function1<String, Unit> e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, String str2, String str3, String str4, Function1<? super String, Unit> function1) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = function1;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            super.b(e, errMsg);
            HashSet hashSet = DeviceIdManager.fetchingSkuId;
            String str = this.c;
            synchronized (hashSet) {
                DeviceIdManager.fetchingSkuId.remove(str);
            }
            String message = e != null ? e.getMessage() : null;
            gp4.b("DeviceIdManager", "fetchSkuIdImageIfNeed fail " + message + ", model:" + this.d);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
        @Override // com.oplus.aiunit.vision.mr5
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void c(o06 result) {
            List listFilterNotNull;
            o06.b bVar;
            List<o06.a> listB;
            List listFilterNotNull2;
            Object next;
            Object obj;
            Object next2;
            super.c(result);
            String strB = null;
            try {
                if (result != null) {
                    try {
                        List<o06.b> listB2 = result.b();
                        listFilterNotNull = listB2 != null ? CollectionsKt.filterNotNull(listB2) : null;
                    } catch (Exception e) {
                        gp4.b("DeviceIdManager", "fetchSkuIdImageIfNeed parse error:" + e.getMessage());
                        HashSet hashSet = DeviceIdManager.fetchingSkuId;
                        String str = this.c;
                        synchronized (hashSet) {
                            DeviceIdManager.fetchingSkuId.remove(str);
                            return;
                        }
                    }
                }
                if (listFilterNotNull == null) {
                    listFilterNotNull = CollectionsKt.emptyList();
                }
                if (listFilterNotNull.isEmpty()) {
                    HashSet hashSet2 = DeviceIdManager.fetchingSkuId;
                    String str2 = this.c;
                    synchronized (hashSet2) {
                        DeviceIdManager.fetchingSkuId.remove(str2);
                    }
                    return;
                }
                String str3 = this.a;
                if (str3 == null || str3.length() == 0) {
                    bVar = null;
                } else {
                    String str4 = this.a;
                    Iterator it = listFilterNotNull.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it.next();
                            if (TextUtils.equals(((o06.b) next2).c(), str4)) {
                                break;
                            }
                        }
                    }
                    bVar = (o06.b) next2;
                }
                if (bVar == null) {
                    Iterator it2 = listFilterNotNull.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        Object next3 = it2.next();
                        if (((o06.b) next3).e()) {
                            obj = next3;
                            break;
                        }
                    }
                    bVar = (o06.b) obj;
                }
                if (bVar != null && (listB = bVar.b()) != null && (listFilterNotNull2 = CollectionsKt.filterNotNull(listB)) != null) {
                    Iterator it3 = listFilterNotNull2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it3.next();
                            if (TextUtils.equals(((o06.a) next).a(), "picture_id")) {
                                break;
                            }
                        }
                    }
                    o06.a aVar = (o06.a) next;
                    if (aVar != null) {
                        strB = aVar.b();
                    }
                }
                if (strB != null && strB.length() != 0 && !TextUtils.equals(this.b, strB)) {
                    DeviceIdManager.a.j(this.c, strB);
                    gp4.a("DeviceIdManager", "fetchSkuIdImageIfNeed updated " + this.d);
                    Function1<String, Unit> function1 = this.e;
                    if (function1 != null) {
                        function1.invoke(strB);
                    }
                }
                HashSet hashSet3 = DeviceIdManager.fetchingSkuId;
                String str5 = this.c;
                synchronized (hashSet3) {
                    DeviceIdManager.fetchingSkuId.remove(str5);
                }
            } catch (Throwable th) {
                HashSet hashSet4 = DeviceIdManager.fetchingSkuId;
                String str6 = this.c;
                synchronized (hashSet4) {
                    DeviceIdManager.fetchingSkuId.remove(str6);
                    throw th;
                }
            }
        }
    }

    public static final int d(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.j7();
    }

    public final void c(@NotNull String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.length() == 0) {
            return;
        }
        DefaultId defaultId = f().get(model);
        if (defaultId == null || System.currentTimeMillis() - defaultId.getCheckTime() >= 604800000) {
            tp5.a().c(jf8.a(), model, ((Number) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.qv5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(DeviceIdManager.d((DeviceModel) obj));
                }
            })).intValue(), new a(model));
            return;
        }
        gp4.a("DeviceIdManager", "downloadModelDefaultId " + model + " already download,time in 7day");
    }

    public final void e(@Nullable String mac, @Nullable String model, @Nullable String currentImageUrl, boolean alwaysUpdate, @Nullable String skuCode, int deviceType, @Nullable Function1<? super String, Unit> onUrlUpdated) {
        if ((!alwaysUpdate && currentImageUrl != null && currentImageUrl.length() != 0) || mac == null || mac.length() == 0 || model == null || model.length() == 0) {
            return;
        }
        HashSet<String> hashSet = fetchingSkuId;
        synchronized (hashSet) {
            if (hashSet.add(mac)) {
                Unit unit = Unit.INSTANCE;
                tp5.a().c(jf8.a(), model, deviceType, new b(skuCode, currentImageUrl, mac, model, onUrlUpdated));
            }
        }
    }

    public final HashMap<String, DefaultId> f() {
        HashMap<String, DefaultId> map;
        try {
            map = (HashMap) new Gson().fromJson(SPManager.t("model_default_id"), new TypeToken<HashMap<String, DefaultId>>() { // from class: com.heytap.health.manager.DeviceIdManager$getDefaultId$1
            }.getType());
        } catch (Exception unused) {
            gp4.b("DeviceIdManager", "picture id parse error");
            map = null;
        }
        return map == null ? new HashMap<>() : map;
    }

    @Nullable
    public final String g(@Nullable String mac, @Nullable String model) {
        DefaultId defaultId;
        String str = mac != null ? a.h().get(mac) : null;
        if (str != null && str.length() != 0) {
            return str;
        }
        if (model == null || (defaultId = a.f().get(model)) == null) {
            return null;
        }
        return defaultId.getImageUrl();
    }

    public final HashMap<String, String> h() {
        HashMap<String, String> map;
        try {
            map = (HashMap) new Gson().fromJson(SPManager.t("sku_id"), new TypeToken<HashMap<String, String>>() { // from class: com.heytap.health.manager.DeviceIdManager$getSkuIdByMac$1
            }.getType());
        } catch (Exception unused) {
            gp4.b("DeviceIdManager", "picture id parse error");
            map = null;
        }
        return map == null ? new HashMap<>() : map;
    }

    public final void i(@NotNull String model, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        HashMap<String, DefaultId> mapF = f();
        mapF.put(model, new DefaultId(imageUrl, System.currentTimeMillis()));
        SPManager.B("model_default_id", new Gson().toJson(mapF));
    }

    public final void j(@NotNull String mac, @NotNull String imgUrl) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        HashMap<String, String> mapH = h();
        mapH.put(mac, imgUrl);
        SPManager.B("sku_id", new Gson().toJson(mapH));
    }
}
