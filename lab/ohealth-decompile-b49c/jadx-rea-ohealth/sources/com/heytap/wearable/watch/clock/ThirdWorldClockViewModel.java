package com.heytap.wearable.watch.clock;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.wearable.clock.ClockMsg;
import com.heytap.wearable.watch.clock.ThirdWorldClockViewModel;
import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import com.oplus.aiunit.vision.da3;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.nf8;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.o75;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\t*\u0002RV\u0018\u0000 Z2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003[\\]B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\nJ\u001d\u0010\u001b\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\nJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010$\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019¢\u0006\u0004\b'\u0010\u001cJ\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010+J\u0017\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J'\u00105\u001a\u00020\b2\u0016\u00104\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`3H\u0016¢\u0006\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u0002080<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020H0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR \u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00190L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006^"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/oplus/aiunit/vision/up4$a;", "Lcom/oplus/aiunit/vision/mq5;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "K", "H", "N", "B", UserInfo.SEX_FEMALE, "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "old", "new", "", "D", "(Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)Z", ExifInterface.LONGITUDE_EAST, "()Z", "onCleared", "", "cities", "M", "(Ljava/util/List;)V", "G", "city", "z", "(Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)V", "", "", "timezoneIds", "I", "(Ljava/util/Set;)V", "reorderedList", "L", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "appListChange", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "set", "m5", "(Ljava/util/HashSet;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "j", "Landroidx/lifecycle/LiveData;", "C", "()Landroidx/lifecycle/LiveData;", "uiState", "k", "Ljava/lang/Boolean;", "clockInstalled", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "pendingList", "", CmcdData.OBJECT_TYPE_MANIFEST, "J", "lastMinuteEpoch", "Landroidx/lifecycle/Observer;", "n", "Landroidx/lifecycle/Observer;", "watchSpUpdatedObserver", "o", "watchCityListUpdatedObserver", "com/heytap/wearable/watch/clock/ThirdWorldClockViewModel$minuteTickReceiver$1", TtmlNode.TAG_P, "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$minuteTickReceiver$1;", "minuteTickReceiver", "com/heytap/wearable/watch/clock/ThirdWorldClockViewModel$syncAckListener$1", "q", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$syncAckListener$1;", "syncAckListener", "r", "b", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThirdWorldClockViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1573#2:347\n1604#2,4:348\n*S KotlinDebug\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel\n*L\n188#1:347\n188#1:348,4\n*E\n"})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel extends AndroidViewModel implements up4.a, mq5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<c> _uiState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final LiveData<c> uiState;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public volatile Boolean clockInstalled;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public List<WorldClockCityData> pendingList;

    /* renamed from: m, reason: from kotlin metadata */
    public volatile long lastMinuteEpoch;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Observer<Long> watchSpUpdatedObserver;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<WorldClockCityData>> watchCityListUpdatedObserver;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ThirdWorldClockViewModel$minuteTickReceiver$1 minuteTickReceiver;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final ThirdWorldClockViewModel$syncAckListener$1 syncAckListener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a$a;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a$b;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a$c;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a$a;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$a$a, reason: collision with other inner class name */
        public static final class C0499a extends a {

            @NotNull
            public static final C0499a a = new C0499a();

            public C0499a() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a$b;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a$c;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a;", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "list", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$a$c, reason: from toString */
        public static final /* data */ class Success extends a {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<WorldClockCityData> list;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<WorldClockCityData> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "list");
                this.list = list;
            }

            @NotNull
            public final List<WorldClockCityData> a() {
                return this.list;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.list, ((Success) other).list);
            }

            public int hashCode() {
                return this.list.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(list=" + this.list + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "", "<init>", "()V", "f", "e", CmcdData.STREAMING_FORMAT_HLS, "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "g", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$a;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$b;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$c;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$d;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$e;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$f;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$g;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$h;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$i;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$a;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends c {

            @NotNull
            public static final a a = new a();

            public a() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$b;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends c {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$c;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "list", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$c$c, reason: collision with other inner class name and from toString */
        public static final /* data */ class Content extends c {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<WorldClockCityData> list;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Content(@NotNull List<WorldClockCityData> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "list");
                this.list = list;
            }

            @NotNull
            public final List<WorldClockCityData> a() {
                return this.list;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Content) && Intrinsics.areEqual(this.list, ((Content) other).list);
            }

            public int hashCode() {
                return this.list.hashCode();
            }

            @NotNull
            public String toString() {
                return "Content(list=" + this.list + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$d;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d extends c {

            @NotNull
            public static final d a = new d();

            public d() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$e;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class e extends c {

            @NotNull
            public static final e a = new e();

            public e() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$f;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class f extends c {

            @NotNull
            public static final f a = new f();

            public f() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$g;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "list", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$c$g, reason: from toString */
        public static final /* data */ class SendToWatch extends c {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<WorldClockCityData> list;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SendToWatch(@NotNull List<WorldClockCityData> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "list");
                this.list = list;
            }

            @NotNull
            public final List<WorldClockCityData> a() {
                return this.list;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SendToWatch) && Intrinsics.areEqual(this.list, ((SendToWatch) other).list);
            }

            public int hashCode() {
                return this.list.hashCode();
            }

            @NotNull
            public String toString() {
                return "SendToWatch(list=" + this.list + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$h;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class h extends c {

            @NotNull
            public static final h a = new h();

            public h() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c$i;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$c;", "<init>", "()V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class i extends c {

            @NotNull
            public static final i a = new i();

            public i() {
                super(null);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$minuteTickReceiver$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$syncAckListener$1] */
    public ThirdWorldClockViewModel(@NotNull Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<c> mutableLiveData = new MutableLiveData<>();
        this._uiState = mutableLiveData;
        this.uiState = mutableLiveData;
        this.lastMinuteEpoch = -1L;
        Observer<Long> observer = new Observer() { // from class: com.oplus.aiunit.vision.gbn
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ThirdWorldClockViewModel.P(this.i, ((Long) obj).longValue());
            }
        };
        this.watchSpUpdatedObserver = observer;
        Observer<List<WorldClockCityData>> observer2 = new Observer() { // from class: com.oplus.aiunit.vision.hbn
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ThirdWorldClockViewModel.O(this.i, (List) obj);
            }
        };
        this.watchCityListUpdatedObserver = observer2;
        this.minuteTickReceiver = new BroadcastReceiver() { // from class: com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$minuteTickReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1513032534) {
                        if (iHashCode != 502473491) {
                            if (iHashCode != 505380757 || !action.equals("android.intent.action.TIME_SET")) {
                                return;
                            }
                        } else if (!action.equals("android.intent.action.TIMEZONE_CHANGED")) {
                            return;
                        }
                    } else if (!action.equals("android.intent.action.TIME_TICK")) {
                        return;
                    }
                    this.a.B();
                }
            }
        };
        this.syncAckListener = new np4.a() { // from class: com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$syncAckListener$1
            @Override // com.oplus.aiunit.vision.np4.a
            public void onMessageReceived(tq5.c role, String mac, MessageEvent event) {
                List list;
                Intrinsics.checkNotNullParameter(role, "role");
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getCommandId() == 12 && (list = this.i.pendingList) != null) {
                    this.i.pendingList = null;
                    this.i.K();
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.i), null, null, new ThirdWorldClockViewModel$syncAckListener$1$onMessageReceived$1(this.i, list, null), 3, null);
                }
            }
        };
        lo4.businessApi.c(lo4.managerApi.p(tq5.a.c), this);
        lo4.devicePrimary.nodeApi.h(this);
        WorldClockRepository worldClockRepository = WorldClockRepository.a;
        worldClockRepository.f().observeForever(observer);
        worldClockRepository.e().observeForever(observer2);
        H();
        G();
    }

    public static final void O(ThirdWorldClockViewModel thirdWorldClockViewModel, List cityList) {
        Intrinsics.checkNotNullParameter(cityList, "cityList");
        thirdWorldClockViewModel._uiState.postValue(cityList.isEmpty() ? c.e.a : new c.Content(cityList));
    }

    public static final void P(ThirdWorldClockViewModel thirdWorldClockViewModel, long j) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(thirdWorldClockViewModel), null, null, new ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1(thirdWorldClockViewModel, null), 3, null);
    }

    public final void A() {
        try {
            lo4.deviceMultiple.messageApi.k(tq5.a.c, 10, 12, this.syncAckListener);
        } catch (Exception e) {
            o75.b("ThirdWorldClockVM", "addSyncAckListener error: " + e.getMessage());
        }
    }

    public final void B() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 60000;
        if (jCurrentTimeMillis == this.lastMinuteEpoch) {
            return;
        }
        this.lastMinuteEpoch = jCurrentTimeMillis;
        this._uiState.postValue(c.h.a);
    }

    @NotNull
    public final LiveData<c> C() {
        return this.uiState;
    }

    public final boolean D(WorldClockCityData old, WorldClockCityData worldClockCityData) {
        return (old.getCityId() <= 0 || worldClockCityData.getCityId() <= 0) ? Intrinsics.areEqual(old.getTimezoneId(), worldClockCityData.getTimezoneId()) : old.getCityId() == worldClockCityData.getCityId();
    }

    public final boolean E() {
        return nf8.b(getApplication()) && !da3.a(lo4.managerApi.p(tq5.a.c)).D();
    }

    public final void F() {
        this._uiState.postValue(c.f.a);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThirdWorldClockViewModel$loadWorldClockList$1(this, null), 3, null);
    }

    public final void G() {
        if (Intrinsics.areEqual(this.clockInstalled, Boolean.FALSE) || E()) {
            this._uiState.postValue(c.i.a);
        } else {
            F();
        }
    }

    public final void H() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_TICK");
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            orf.a(getApplication(), this.minuteTickReceiver, intentFilter, 4);
        } catch (Exception e) {
            o75.b("ThirdWorldClockVM", "registerMinuteTickReceiver error: " + e.getMessage());
        }
    }

    public final void I(@NotNull Set<String> timezoneIds) {
        Intrinsics.checkNotNullParameter(timezoneIds, "timezoneIds");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThirdWorldClockViewModel$removeCities$1(this, timezoneIds, null), 3, null);
    }

    public final void K() {
        try {
            lo4.deviceMultiple.messageApi.q(tq5.a.c, 10, 12, this.syncAckListener);
        } catch (Exception e) {
            o75.b("ThirdWorldClockVM", "removeSyncAckListener error: " + e.getMessage());
        }
    }

    public final void L(@NotNull List<WorldClockCityData> reorderedList) {
        Intrinsics.checkNotNullParameter(reorderedList, "reorderedList");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThirdWorldClockViewModel$reorderCities$1(reorderedList, this, null), 3, null);
    }

    public final void M(@NotNull List<WorldClockCityData> cities) {
        Intrinsics.checkNotNullParameter(cities, "cities");
        try {
            List<WorldClockCityData> list = cities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WorldClockCityData worldClockCityData = (WorldClockCityData) obj;
                arrayList.add(ClockMsg.ClockCityListResponse.ClockCityInfo.newBuilder().setClockCityId(worldClockCityData.getCityId() > 0 ? worldClockCityData.getCityId() : worldClockCityData.getTimezoneId().hashCode() & Integer.MAX_VALUE).setClockName(worldClockCityData.getCityName()).setClockTimezone(worldClockCityData.getTimezoneId()).setClockSortPos(i).setClockOffset(TimeZone.getTimeZone(worldClockCityData.getTimezoneId()).getOffset(System.currentTimeMillis()) / 1000).build());
                i = i2;
            }
            ClockMsg.ClockCityListResponse clockCityListResponseBuild = ClockMsg.ClockCityListResponse.newBuilder().addAllClockCityList(arrayList).build();
            o75.a("ThirdWorldClockVM", "sendDataToWatch: size=" + cities.size());
            lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, 11, clockCityListResponseBuild.toByteArray()));
        } catch (Exception e) {
            o75.b("ThirdWorldClockVM", "sendDataToWatch error: " + e.getMessage());
        }
    }

    public final void N() {
        try {
            orf.c(getApplication(), this.minuteTickReceiver);
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void appListChange(@NotNull AppListBean appListBean) {
        Intrinsics.checkNotNullParameter(appListBean, "appListBean");
        boolean zContains = appListBean.getInstallAppSet().contains(4);
        o75.c("ThirdWorldClockVM", "appListChange clockInstalled=" + zContains);
        if (!zContains) {
            this.clockInstalled = Boolean.FALSE;
            this._uiState.postValue(c.i.a);
        } else if (Intrinsics.areEqual(this.clockInstalled, Boolean.FALSE)) {
            this.clockInstalled = Boolean.TRUE;
            G();
        }
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void m5(@NotNull HashSet<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        set.add(4);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.pendingList = null;
        K();
        N();
        WorldClockRepository worldClockRepository = WorldClockRepository.a;
        worldClockRepository.f().removeObserver(this.watchSpUpdatedObserver);
        worldClockRepository.e().removeObserver(this.watchCityListUpdatedObserver);
        super.onCleared();
        lo4.businessApi.b(this);
        lo4.devicePrimary.nodeApi.e(this);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        o75.c("ThirdWorldClockVM", "onPeerConnected");
        G();
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        o75.c("ThirdWorldClockVM", "onPeerDisconnected");
        this._uiState.postValue(c.d.a);
    }

    public final void z(@NotNull WorldClockCityData city) {
        Intrinsics.checkNotNullParameter(city, "city");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ThirdWorldClockViewModel$addCity$1(this, city, null), 3, null);
    }
}
