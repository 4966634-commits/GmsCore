package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/es5;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "b", "e", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,310:1\n1068#2:311\n1491#2:312\n1516#2,3:313\n1519#2,3:323\n1869#2,2:327\n1491#2:330\n1516#2,3:331\n1519#2,3:341\n1068#2:345\n1869#2,2:346\n382#3,7:316\n382#3,7:334\n216#4:326\n217#4:329\n216#4:344\n217#4:348\n*S KotlinDebug\n*F\n+ 1 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants\n*L\n219#1:311\n220#1:312\n220#1:313,3\n220#1:323,3\n223#1:327,2\n234#1:330\n234#1:331,3\n234#1:341,3\n237#1:345\n238#1:346,2\n220#1:316,7\n234#1:334,7\n221#1:326\n221#1:329\n235#1:344\n235#1:348\n*E\n"})
/* loaded from: classes10.dex */
public final class es5 {
    public static final int A;

    @NotNull
    public static final String B;
    public static final int C;

    @NotNull
    public static final String D;

    @NotNull
    public static final String E;
    public static final int F;

    @NotNull
    public static final String G;

    @NotNull
    public static final String H;
    public static final int I;

    @NotNull
    public static final String J;

    @NotNull
    public static final String K;

    @NotNull
    public static final String L;

    @NotNull
    public static final String M;

    @NotNull
    public static final String N;

    @NotNull
    public static final String O;

    @NotNull
    public static final String P;

    @NotNull
    public static final String Q;

    @NotNull
    public static final String R;

    @NotNull
    public static final String S;

    @NotNull
    public static final String T;

    @NotNull
    public static final String U;

    @NotNull
    public static final String V;

    @NotNull
    public static final String W;

    @NotNull
    public static final String X;

    @NotNull
    public static final String Y;

    @NotNull
    public static final String Z;

    @NotNull
    public static final String a0;

    @NotNull
    public static final String b0;

    @NotNull
    public static final String c0;

    @NotNull
    public static final String d0;

    @NotNull
    public static final String e0;

    @NotNull
    public static final Lazy<List<DeviceParams>> f0;

    @NotNull
    public static final Lazy<List<List<String>>> g0;

    @NotNull
    public static final Lazy<Map<Integer, List<List<String>>>> h0;

    @NotNull
    public static final String t;

    @NotNull
    public static final String u;
    public static final int v;

    @NotNull
    public static final String w;

    @NotNull
    public static final String x;

    @NotNull
    public static final String y;

    @NotNull
    public static final String z;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String b = n43.t() + n43.k() + n43.b() + n43.i() + n43.k() + n43.b();

    @NotNull
    public static final String c = n43.t() + n43.k() + n43.b() + n43.i() + n43.k() + n43.d();

    @NotNull
    public static final String d = n43.y() + n43.b() + n43.a() + n43.b() + n43.p() + n43.s();
    public static final int e = 1;

    @NotNull
    public static final String f = n43.t() + n43.y() + n43.b() + n43.i() + n43.y() + n43.h();

    @NotNull
    public static final String g = n43.t() + n43.y() + n43.b() + n43.i() + n43.y() + n43.g();

    @NotNull
    public static final String h = n43.t() + n43.y() + n43.b() + n43.i() + n43.y() + n43.b() + n43.c();
    public static final int i = 2;

    @NotNull
    public static final String j = n43.y() + n43.d() + n43.a() + n43.b() + n43.o() + n43.k();
    public static final int k = 4;

    @NotNull
    public static final String l = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.a() + n43.b();
    public static final int m = 5;

    @NotNull
    public static final String n = n43.t() + n43.k() + n43.k() + n43.m() + n43.c() + n43.b() + n43.f();
    public static final int o = 6;

    @NotNull
    public static final String p = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.d() + n43.b();

    @NotNull
    public static final String q = n43.t() + n43.u() + n43.y() + n43.y() + n43.m() + n43.c() + n43.d() + n43.b();
    public static final int r = 9;

    @NotNull
    public static final String s = n43.t() + n43.u() + n43.y() + n43.y() + n43.m() + n43.c() + n43.d() + n43.e();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants\n*L\n1#1,328:1\n219#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((DeviceParams) t2).getGroupId()), Integer.valueOf(((DeviceParams) t).getGroupId()));
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\bG\n\u0002\u0010$\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\f\"\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001a\u0010!\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u001a\u0010'\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010)\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$R\u001a\u0010+\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010\u001eR\u001a\u0010-\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$R\u001a\u0010/\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b0\u0010\u001eR\u001a\u00101\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b2\u0010$R\u001a\u00103\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010\u001c\u001a\u0004\b4\u0010\u001eR\u001a\u00105\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010$R\u001a\u00107\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b7\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001a\u00108\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b8\u0010\u001c\u001a\u0004\b9\u0010\u001eR\u001a\u0010:\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b:\u0010\u001c\u001a\u0004\b;\u0010\u001eR\u001a\u0010<\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b<\u0010\u001c\u001a\u0004\b=\u0010\u001eR\u001a\u0010>\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b>\u0010\u001c\u001a\u0004\b?\u0010\u001eR\u001a\u0010@\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b@\u0010\u001c\u001a\u0004\bA\u0010\u001eR\u001a\u0010B\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bB\u0010\u001c\u001a\u0004\bC\u0010\u001eR\u001a\u0010D\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bD\u0010\u001c\u001a\u0004\bE\u0010\u001eR\u001a\u0010F\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bF\u0010\u001c\u001a\u0004\bG\u0010\u001eR\u001a\u0010H\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bH\u0010\u001c\u001a\u0004\bI\u0010\u001eR\u001a\u0010J\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bJ\u0010\u001c\u001a\u0004\bK\u0010\u001eR\u001a\u0010L\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bL\u0010\u001c\u001a\u0004\bM\u0010\u001eR\u001a\u0010N\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bN\u0010\u001c\u001a\u0004\bO\u0010\u001eR\u001a\u0010P\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bP\u0010\u001c\u001a\u0004\bQ\u0010\u001eR\u001a\u0010R\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bR\u0010\u001c\u001a\u0004\bS\u0010\u001eR\u001a\u0010T\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\bT\u0010\u001c\u001a\u0004\bU\u0010\u001eR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR3\u0010_\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00130\u00130[8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lcom/oplus/aiunit/vision/es5$b;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/es5$e;", "deviceList", "", "groupId", "Lcom/oplus/aiunit/vision/es5$d;", "deviceGroup", "deviceType", "", "Lkotlin/Pair;", "", "modelAndBTName", "", "b", "(Ljava/util/List;ILcom/oplus/aiunit/vision/es5$d;I[Lkotlin/Pair;)V", "", "w", "(I)Ljava/util/List;", "model", "n", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/es5$d;", TtmlNode.TAG_P, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/es5$e;", "BAND_DEVICE_MODEL", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "BAND_ONELUS_MODEL", "g", "BAND1_GROUPID", "I", "e", "()I", "WATCH_BIG", "C", "WATCH_BIG_PRO", "D", "W1_GROUPID", "B", "WATCH_RX_MODEL", UserInfo.SEX_FEMALE, "RX_GROUPID", "x", "WATCH_FREE_COMMON_MODEL", ExifInterface.LONGITUDE_EAST, "WF_GROUPID", "G", "HEISENBERG_COMMON_MODEL", "t", "HSB_GROUPID", "u", "WUYI_WATCH_MODEL", "EMEI_WATCH_MODEL", "q", "BAGEL_WATCH_MODEL", "d", "STARRIVER_MODEL", "y", "CHILIE_MODEL", "j", "ASTRA_MODEL", "c", "HALO_MODEL", CmcdData.STREAMING_FORMAT_SS, "COLUMBUS_WATCH_OPPO", CmcdData.STREAM_TYPE_LIVE, "COLUMBUS_WATCH_OPLUS", "k", "IWATCH_WATCH", "v", "TAYCAN_WATCH_OPPO", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "TAYCAN_WATCH_OPLUS", "z", "FLYER_WATCH", "r", "WINDRIDER_WATCH", "H", "BT_NAME_PREFIX_ONE_PLUS", CmcdData.STREAMING_FORMAT_HLS, "BT_NAME_PREFIX_ONE_PLUS_BAND", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "DeviceList$delegate", "Lkotlin/Lazy;", "o", "()Ljava/util/List;", "DeviceList", "", "DEVICETYPE_TO_MODELS$delegate", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/util/Map;", "DEVICETYPE_TO_MODELS", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n13472#2,2:311\n774#3:313\n865#3,2:314\n1563#3:316\n1634#3,3:317\n295#3,2:321\n1#4:320\n*S KotlinDebug\n*F\n+ 1 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants$Companion\n*L\n209#1:311,2\n248#1:313\n248#1:314,2\n249#1:316\n249#1:317,3\n258#1:321,2\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.es5$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String A() {
            return es5.D;
        }

        public final int B() {
            return es5.i;
        }

        @NotNull
        public final String C() {
            return es5.f;
        }

        @NotNull
        public final String D() {
            return es5.h;
        }

        @NotNull
        public final String E() {
            return es5.l;
        }

        @NotNull
        public final String F() {
            return es5.j;
        }

        public final int G() {
            return es5.m;
        }

        @NotNull
        public final String H() {
            return es5.H;
        }

        @NotNull
        public final String I() {
            return es5.p;
        }

        public final void b(List<DeviceParams> deviceList, int groupId, BaseDevice deviceGroup, int deviceType, Pair<String, String>... modelAndBTName) {
            for (Pair<String, String> pair : modelAndBTName) {
                deviceList.add(new DeviceParams(pair.getFirst(), pair.getSecond(), deviceType, groupId, deviceGroup));
            }
        }

        @NotNull
        public final String c() {
            return es5.w;
        }

        @NotNull
        public final String d() {
            return es5.s;
        }

        public final int e() {
            return es5.e;
        }

        @NotNull
        public final String f() {
            return es5.b;
        }

        @NotNull
        public final String g() {
            return es5.d;
        }

        @NotNull
        public final String h() {
            return es5.L;
        }

        @NotNull
        public final String i() {
            return es5.M;
        }

        @NotNull
        public final String j() {
            return es5.u;
        }

        @NotNull
        public final String k() {
            return es5.z;
        }

        @NotNull
        public final String l() {
            return es5.y;
        }

        @NotNull
        public final Map<Integer, List<List<String>>> m() {
            return (Map) es5.h0.getValue();
        }

        @Nullable
        public final BaseDevice n(@NotNull String model) {
            Object next;
            Intrinsics.checkNotNullParameter(model, "model");
            Iterator<T> it = o().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((DeviceParams) next).getModel(), model)) {
                    break;
                }
            }
            DeviceParams deviceParams = (DeviceParams) next;
            if (deviceParams != null) {
                return deviceParams.getBaseDevice();
            }
            return null;
        }

        @NotNull
        public final List<DeviceParams> o() {
            return (List) es5.f0.getValue();
        }

        @Nullable
        public final DeviceParams p(@Nullable String model) {
            Object next;
            Iterator<T> it = o().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((DeviceParams) next).getModel(), model)) {
                    break;
                }
            }
            return (DeviceParams) next;
        }

        @NotNull
        public final String q() {
            return es5.q;
        }

        @NotNull
        public final String r() {
            return es5.G;
        }

        @NotNull
        public final String s() {
            return es5.x;
        }

        @NotNull
        public final String t() {
            return es5.n;
        }

        public final int u() {
            return es5.o;
        }

        @NotNull
        public final String v() {
            return es5.B;
        }

        @NotNull
        public final List<String> w(int groupId) {
            List<DeviceParams> listO = o();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listO) {
                if (((DeviceParams) obj).getGroupId() == groupId) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((DeviceParams) it.next()).getModel());
            }
            return arrayList2;
        }

        public final int x() {
            return es5.k;
        }

        @NotNull
        public final String y() {
            return es5.t;
        }

        @NotNull
        public final String z() {
            return es5.E;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants\n*L\n1#1,328:1\n237#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((DeviceParams) t2).getGroupId()), Integer.valueOf(((DeviceParams) t).getGroupId()));
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\rB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d;", "", "", "defaultModel", "", "date", "<init>", "(Ljava/lang/String;F)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getDefaultModel", "b", UserInfo.SEX_FEMALE, "()F", "Lcom/oplus/aiunit/vision/es5$d$a;", "Lcom/oplus/aiunit/vision/es5$d$b;", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.es5$d, reason: from toString */
    public static abstract class BaseDevice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String defaultModel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float date;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a;", "Lcom/oplus/aiunit/vision/es5$d;", "", "defaultModel", "", "date", "<init>", "(Ljava/lang/String;F)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "f", "d", "b", "c", "g", "Lcom/oplus/aiunit/vision/es5$d$a$a;", "Lcom/oplus/aiunit/vision/es5$d$a$b;", "Lcom/oplus/aiunit/vision/es5$d$a$c;", "Lcom/oplus/aiunit/vision/es5$d$a$d;", "Lcom/oplus/aiunit/vision/es5$d$a$e;", "Lcom/oplus/aiunit/vision/es5$d$a$f;", "Lcom/oplus/aiunit/vision/es5$d$a$g;", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.es5$d$a */
        public static abstract class a extends BaseDevice {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$a;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$a, reason: collision with other inner class name */
            public static final class C0525a extends a {

                @NotNull
                public static final C0525a c = new C0525a();

                public C0525a() {
                    super(es5.INSTANCE.f(), 19.0301f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$b;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$b */
            public static final class b extends a {

                @NotNull
                public static final b c = new b();

                public b() {
                    super(es5.INSTANCE.l(), 25.0416f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$c;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$c */
            public static final class c extends a {

                @NotNull
                public static final c c = new c();

                public c() {
                    super(es5.INSTANCE.r(), 26.0212f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$d;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$d, reason: collision with other inner class name */
            public static final class C0526d extends a {

                @NotNull
                public static final C0526d c = new C0526d();

                public C0526d() {
                    super(es5.INSTANCE.t(), 21.1221f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$e;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$e */
            public static final class e extends a {

                @NotNull
                public static final e c = new e();

                public e() {
                    super(es5.INSTANCE.F(), 20.0301f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$f;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$f */
            public static final class f extends a {

                @NotNull
                public static final f c = new f();

                public f() {
                    super(es5.INSTANCE.E(), 21.0913f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$a$g;", "Lcom/oplus/aiunit/vision/es5$d$a;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$a$g */
            public static final class g extends a {

                @NotNull
                public static final g c = new g();

                public g() {
                    super(es5.INSTANCE.H(), 26.0213f, null);
                }
            }

            public /* synthetic */ a(String str, float f2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, f2);
            }

            public a(String str, float f2) {
                super(str, f2, null);
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b;", "Lcom/oplus/aiunit/vision/es5$d;", "", "defaultModel", "", "date", "<init>", "(Ljava/lang/String;F)V", "f", "c", "b", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "Lcom/oplus/aiunit/vision/es5$d$b$a;", "Lcom/oplus/aiunit/vision/es5$d$b$b;", "Lcom/oplus/aiunit/vision/es5$d$b$c;", "Lcom/oplus/aiunit/vision/es5$d$b$d;", "Lcom/oplus/aiunit/vision/es5$d$b$e;", "Lcom/oplus/aiunit/vision/es5$d$b$f;", "Lcom/oplus/aiunit/vision/fs5;", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.es5$d$b */
        public static abstract class b extends BaseDevice {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b$a;", "Lcom/oplus/aiunit/vision/es5$d$b;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$b$a */
            public static final class a extends b {

                @NotNull
                public static final a c = new a();

                public a() {
                    super(es5.INSTANCE.c(), 24.0813f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b$b;", "Lcom/oplus/aiunit/vision/es5$d$b;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$b$b, reason: collision with other inner class name */
            public static final class C0527b extends b {

                @NotNull
                public static final C0527b c = new C0527b();

                public C0527b() {
                    super(es5.INSTANCE.d(), 24.0308f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b$c;", "Lcom/oplus/aiunit/vision/es5$d$b;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$b$c */
            public static final class c extends b {

                @NotNull
                public static final c c = new c();

                public c() {
                    super(es5.INSTANCE.I(), 23.0325f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b$d;", "Lcom/oplus/aiunit/vision/es5$d$b;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$b$d, reason: collision with other inner class name */
            public static final class C0528d extends b {

                @NotNull
                public static final C0528d c = new C0528d();

                public C0528d() {
                    super(es5.INSTANCE.y(), 24.0625f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b$e;", "Lcom/oplus/aiunit/vision/es5$d$b;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$b$e */
            public static final class e extends b {

                @NotNull
                public static final e c = new e();

                public e() {
                    super(es5.INSTANCE.A(), 25.0623f, null);
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/es5$d$b$f;", "Lcom/oplus/aiunit/vision/es5$d$b;", "<init>", "()V", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.oplus.aiunit.vision.es5$d$b$f */
            public static final class f extends b {

                @NotNull
                public static final f c = new f();

                public f() {
                    super(es5.INSTANCE.C(), 19.0601f, null);
                }
            }

            public /* synthetic */ b(String str, float f2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, f2);
            }

            public b(String str, float f2) {
                super(str, f2, null);
            }
        }

        public /* synthetic */ BaseDevice(String str, float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f);
        }

        /* renamed from: a, reason: from getter */
        public final float getDate() {
            return this.date;
        }

        @NotNull
        public String toString() {
            return "BaseDevice(defaultModel='" + this.defaultModel + "', date=" + this.date + ")";
        }

        public BaseDevice(String str, float f) {
            this.defaultModel = str;
            this.date = f;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/es5$e;", "", "", "model", "btNamePrefix", "", "deviceType", "groupId", "Lcom/oplus/aiunit/vision/es5$d;", "deviceGroup", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILcom/oplus/aiunit/vision/es5$d;)V", "toString", "()Ljava/lang/String;", "btName", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "Ljava/lang/String;", "f", "b", "c", "I", "d", "()I", "e", "Lcom/oplus/aiunit/vision/es5$d;", "()Lcom/oplus/aiunit/vision/es5$d;", "Z", "isBand1", "g", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.es5$e, reason: from toString */
    public static final class DeviceParams {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String model;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String btNamePrefix;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int deviceType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int groupId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaseDevice baseDevice;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean isBand1;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/es5$e$a;", "", "<init>", "()V", "", "btName", "", "toUpper", "Ljava/util/regex/Pattern;", "b", "(Ljava/lang/String;Z)Ljava/util/regex/Pattern;", "pattern", "d", "(Ljava/util/regex/Pattern;Ljava/lang/String;)Z", "device_manager_base"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDeviceConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceConstants.kt\ncom/heytap/health/device_manager_base/DeviceConstants$DeviceParams$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.es5$e$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ Pattern c(Companion companion, String str, boolean z, int i, Object obj) {
                if ((i & 2) != 0) {
                    z = true;
                }
                return companion.b(str, z);
            }

            @JvmOverloads
            @NotNull
            public final Pattern a(@NotNull String btName) {
                Intrinsics.checkNotNullParameter(btName, "btName");
                return c(this, btName, false, 2, null);
            }

            @JvmOverloads
            @NotNull
            public final Pattern b(@NotNull String btName, boolean toUpper) {
                Intrinsics.checkNotNullParameter(btName, "btName");
                if (toUpper) {
                    btName = btName.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(btName, "toUpperCase(...)");
                }
                Pattern patternCompile = Pattern.compile("^(" + ((Object) btName) + ")\\W+[0-9A-Z]+$");
                Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
                return patternCompile;
            }

            public final boolean d(@NotNull Pattern pattern, @NotNull String btName) {
                Intrinsics.checkNotNullParameter(pattern, "pattern");
                Intrinsics.checkNotNullParameter(btName, "btName");
                String upperCase = btName.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return pattern.matcher(upperCase).find();
            }

            public Companion() {
            }
        }

        public DeviceParams(@NotNull String model, @NotNull String btNamePrefix, int i, int i2, @NotNull BaseDevice deviceGroup) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(btNamePrefix, "btNamePrefix");
            Intrinsics.checkNotNullParameter(deviceGroup, "deviceGroup");
            this.model = model;
            this.btNamePrefix = btNamePrefix;
            this.deviceType = i;
            this.groupId = i2;
            this.baseDevice = deviceGroup;
            this.isBand1 = i2 == es5.INSTANCE.e();
        }

        public final boolean a(@NotNull String btName) {
            Intrinsics.checkNotNullParameter(btName, "btName");
            Companion companion = INSTANCE;
            boolean zD = companion.d(Companion.c(companion, this.btNamePrefix, false, 2, null), btName);
            return this.isBand1 ? zD && !companion.b("OPPO Band", false).matcher(btName).find() : zD;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getBtNamePrefix() {
            return this.btNamePrefix;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final BaseDevice getBaseDevice() {
            return this.baseDevice;
        }

        /* renamed from: d, reason: from getter */
        public final int getDeviceType() {
            return this.deviceType;
        }

        /* renamed from: e, reason: from getter */
        public final int getGroupId() {
            return this.groupId;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        @NotNull
        public String toString() {
            return "DeviceParams(model='" + this.model + "', btNamePrefix='" + this.btNamePrefix + "', deviceType=" + this.deviceType + ", groupId=" + this.groupId + ", baseDevice=" + this.baseDevice + ")";
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(n43.t());
        sb.append(n43.y());
        sb.append(n43.y());
        sb.append(n43.m());
        sb.append(n43.c());
        sb.append(n43.f());
        sb.append(n43.b());
        t = sb.toString();
        u = n43.t() + n43.u() + n43.y() + n43.y() + n43.m() + n43.c() + n43.f() + n43.b();
        v = 10;
        w = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.e() + n43.c();
        x = n43.t() + n43.u() + n43.y() + n43.m() + n43.c() + n43.e() + n43.c();
        y = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.g() + n43.c();
        z = n43.t() + n43.u() + n43.y() + n43.y() + n43.m() + n43.c() + n43.g() + n43.c();
        A = 11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(n43.A());
        sb2.append(n43.O());
        sb2.append(n43.a());
        sb2.append(n43.a());
        sb2.append(n43.b());
        B = sb2.toString();
        C = 12;
        D = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.g() + n43.b();
        E = n43.t() + n43.u() + n43.y() + n43.y() + n43.m() + n43.c() + n43.g() + n43.b();
        F = 13;
        G = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.g() + n43.g();
        H = n43.t() + n43.y() + n43.y() + n43.m() + n43.c() + n43.g() + n43.f();
        I = 15;
        J = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.k() + n43.A() + n43.I() + n43.C();
        K = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E();
        L = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(n43.t());
        sb3.append(n43.I());
        sb3.append(n43.D());
        sb3.append(n43.u());
        sb3.append(n43.G());
        sb3.append(n43.N());
        sb3.append(n43.L());
        sb3.append(n43.x());
        sb3.append(n43.k());
        sb3.append(n43.A());
        sb3.append(n43.I());
        sb3.append(n43.C());
        M = sb3.toString();
        N = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.n() + n43.K() + n43.D() + n43.D();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(n43.t());
        sb4.append(n43.u());
        sb4.append(n43.u());
        sb4.append(n43.t());
        sb4.append(n43.x());
        sb4.append(n43.k());
        sb4.append(n43.A());
        sb4.append(n43.I());
        sb4.append(n43.C());
        sb4.append(n43.x());
        sb4.append(n43.c());
        O = sb4.toString();
        P = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.z();
        Q = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.c();
        R = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.c() + n43.v();
        S = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.z() + n43.c() + n43.x() + n43.e() + n43.g() + n43.H() + n43.H();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(n43.t());
        sb5.append(n43.u());
        sb5.append(n43.u());
        sb5.append(n43.t());
        sb5.append(n43.x());
        sb5.append(n43.y());
        sb5.append(n43.A());
        sb5.append(n43.M());
        sb5.append(n43.B());
        sb5.append(n43.E());
        sb5.append(n43.x());
        sb5.append(n43.z());
        sb5.append(n43.c());
        T = sb5.toString();
        U = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.d();
        V = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.z() + n43.c() + n43.x() + n43.r() + n43.F() + n43.I() + n43.F();
        W = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.z() + n43.c() + n43.x() + n43.e() + n43.d() + n43.H() + n43.H();
        X = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.d() + n43.x() + n43.e() + n43.d() + n43.H() + n43.H();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(n43.t());
        sb6.append(n43.u());
        sb6.append(n43.u());
        sb6.append(n43.t());
        sb6.append(n43.x());
        sb6.append(n43.y());
        sb6.append(n43.A());
        sb6.append(n43.M());
        sb6.append(n43.B());
        sb6.append(n43.E());
        sb6.append(n43.x());
        sb6.append(n43.w());
        Y = sb6.toString();
        Z = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.q() + n43.F() + n43.M() + n43.D();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(n43.j());
        sb7.append(n43.J());
        sb7.append(n43.J());
        sb7.append(n43.G());
        sb7.append(n43.D());
        sb7.append(n43.x());
        sb7.append(n43.y());
        sb7.append(n43.A());
        sb7.append(n43.M());
        sb7.append(n43.B());
        sb7.append(n43.E());
        a0 = sb7.toString();
        b0 = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.z() + n43.d();
        c0 = n43.t() + n43.I() + n43.D() + n43.u() + n43.G() + n43.N() + n43.L() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.e();
        StringBuilder sb8 = new StringBuilder();
        sb8.append(n43.t());
        sb8.append(n43.u());
        sb8.append(n43.u());
        sb8.append(n43.t());
        sb8.append(n43.x());
        sb8.append(n43.y());
        sb8.append(n43.A());
        sb8.append(n43.M());
        sb8.append(n43.B());
        sb8.append(n43.E());
        sb8.append(n43.x());
        sb8.append(n43.f());
        d0 = sb8.toString();
        e0 = n43.t() + n43.u() + n43.u() + n43.t() + n43.x() + n43.y() + n43.A() + n43.M() + n43.B() + n43.E() + n43.x() + n43.w() + n43.c();
        f0 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bs5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return es5.f();
            }
        });
        g0 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cs5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return es5.d();
            }
        });
        h0 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ds5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return es5.e();
            }
        });
    }

    public static final List d() {
        ArrayList arrayList = new ArrayList();
        List listSortedWith = CollectionsKt.sortedWith(INSTANCE.o(), new a());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listSortedWith) {
            Integer numValueOf = Integer.valueOf(((DeviceParams) obj).getGroupId());
            Object arrayList2 = linkedHashMap.get(numValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ((Iterable) entry.getValue()).iterator();
            while (it.hasNext()) {
                arrayList3.add(((DeviceParams) it.next()).getModel());
            }
            arrayList.add(arrayList3);
        }
        return arrayList;
    }

    public static final Map e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<DeviceParams> listO = INSTANCE.o();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : listO) {
            Integer numValueOf = Integer.valueOf(((DeviceParams) obj).getDeviceType());
            Object arrayList = linkedHashMap2.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = CollectionsKt.sortedWith(list, new c()).iterator();
            while (it.hasNext()) {
                arrayList2.add(((DeviceParams) it.next()).getModel());
            }
            linkedHashMap.put(Integer.valueOf(iIntValue), CollectionsKt.mutableListOf(arrayList2));
        }
        return linkedHashMap;
    }

    public static final List f() {
        ArrayList arrayList = new ArrayList();
        Companion companion = INSTANCE;
        int i2 = I;
        companion.b(arrayList, i2, BaseDevice.a.g.c, 3, TuplesKt.to(H, e0));
        companion.b(arrayList, i2, BaseDevice.a.c.c, 3, TuplesKt.to(G, d0));
        companion.b(arrayList, F, BaseDevice.b.e.c, 1, TuplesKt.to(D, b0), TuplesKt.to(E, c0));
        companion.b(arrayList, C, fs5.c, 7, TuplesKt.to(B, a0));
        companion.b(arrayList, A, BaseDevice.a.b.c, 3, TuplesKt.to(y, Y), TuplesKt.to(z, Z));
        int i3 = v;
        BaseDevice.b.C0528d c0528d = BaseDevice.b.C0528d.c;
        String str = t;
        companion.b(arrayList, i3, c0528d, 1, TuplesKt.to(str, T), TuplesKt.to(str, S), TuplesKt.to(u, U));
        BaseDevice.b.a aVar = BaseDevice.b.a.c;
        String str2 = w;
        companion.b(arrayList, i3, aVar, 1, TuplesKt.to(str2, V), TuplesKt.to(str2, W), TuplesKt.to(x, X));
        int i4 = r;
        companion.b(arrayList, i4, BaseDevice.b.c.c, 1, TuplesKt.to(p, P), TuplesKt.to(q, Q));
        companion.b(arrayList, i4, BaseDevice.b.C0527b.c, 1, TuplesKt.to(s, R));
        companion.b(arrayList, o, BaseDevice.a.C0526d.c, 2, TuplesKt.to(n, O));
        companion.b(arrayList, m, BaseDevice.a.f.c, 1, TuplesKt.to(l, N));
        companion.b(arrayList, k, BaseDevice.a.e.c, 3, TuplesKt.to(j, L));
        int i5 = i;
        BaseDevice.b.f fVar = BaseDevice.b.f.c;
        String str3 = h;
        String str4 = K;
        companion.b(arrayList, i5, fVar, 1, TuplesKt.to(str3, str4), TuplesKt.to(g, str4), TuplesKt.to(f, str4));
        int i6 = e;
        BaseDevice.a.C0525a c0525a = BaseDevice.a.C0525a.c;
        String str5 = b;
        String str6 = J;
        companion.b(arrayList, i6, c0525a, 2, TuplesKt.to(str5, str6), TuplesKt.to(c, str6), TuplesKt.to(d, M));
        return arrayList;
    }
}
