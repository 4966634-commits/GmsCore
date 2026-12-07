package com.oplus.aiunit.vision;

import android.app.Notification;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationChannelCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.task.ThreadUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/y0b;", "", "<init>", "()V", "", "tag", "", "k", "(Ljava/lang/String;)V", "", "timeMillis", "f", "(Ljava/lang/String;J)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "text", "n", "contentText", "id", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;I)V", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "notificationId", "", "Lcom/oplus/aiunit/vision/y0b$a;", "c", "Ljava/util/List;", "tagCache", "Landroid/os/Handler;", "d", "Lkotlin/Lazy;", "j", "()Landroid/os/Handler;", "workHandler", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogChecker.kt\ncom/heytap/health/base/log/LogChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,195:1\n1869#2,2:196\n1068#2:198\n1222#2,2:199\n1252#2,4:201\n1869#2,2:207\n216#3,2:205\n172#4,2:209\n*S KotlinDebug\n*F\n+ 1 LogChecker.kt\ncom/heytap/health/base/log/LogChecker\n*L\n83#1:196,2\n95#1:198\n96#1:199,2\n96#1:201,4\n136#1:207,2\n111#1:205,2\n153#1:209,2\n*E\n"})
/* loaded from: classes8.dex */
public final class y0b {

    @NotNull
    public static final y0b a = new y0b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger notificationId = new AtomicInteger();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<a> tagCache = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy workHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u0b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return y0b.p();
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/y0b$a;", "", "", "tag", "", "time", "", "notified", "<init>", "(Ljava/lang/String;JZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "J", "c", "()J", "Z", "()Z", "d", "(Z)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String tag;

        /* renamed from: b, reason: from kotlin metadata */
        public final long time;

        /* renamed from: c, reason: from kotlin metadata */
        public boolean notified;

        public a(@NotNull String tag, long j, boolean z) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
            this.time = j;
            this.notified = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getNotified() {
            return this.notified;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* renamed from: c, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        public final void d(boolean z) {
            this.notified = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.tag, aVar.tag) && this.time == aVar.time && this.notified == aVar.notified;
        }

        public int hashCode() {
            return (((this.tag.hashCode() * 31) + Long.hashCode(this.time)) * 31) + Boolean.hashCode(this.notified);
        }

        @NotNull
        public String toString() {
            return this.tag + "-" + this.notified;
        }

        public /* synthetic */ a(String str, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, (i & 4) != 0 ? false : z);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LogChecker.kt\ncom/heytap/health/base/log/LogChecker\n*L\n1#1,328:1\n95#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t).getValue());
        }
    }

    public static final Integer g(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Integer.valueOf(num != null ? 1 + num.intValue() : 1);
    }

    public static final Integer h(Function2 function2, Object obj, Object obj2) {
        return (Integer) function2.invoke(obj, obj2);
    }

    @JvmStatic
    public static final void k(@NotNull final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (ml0.l()) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            a.j().post(new Runnable() { // from class: com.oplus.aiunit.vision.t0b
                @Override // java.lang.Runnable
                public final void run() {
                    y0b.l(tag, jElapsedRealtime);
                }
            });
        }
    }

    public static final void l(String str, long j) {
        a.f(str, j);
    }

    public static final void o(String str) {
        Context contextA = jf8.a();
        TextView textView = new TextView(contextA);
        textView.setText(str);
        textView.setPadding(7, 7, 7, 7);
        textView.setTextSize(6.0f);
        textView.setBackgroundColor(-256);
        Toast toast = new Toast(contextA);
        toast.setView(textView);
        toast.setDuration(0);
        toast.setGravity(48, 0, 0);
        toast.show();
    }

    public static final Handler p() {
        HandlerThread handlerThread = new HandlerThread("LogChecker");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    @WorkerThread
    public final void f(String tag, long timeMillis) {
        List<a> list = tagCache;
        list.add(new a(tag, timeMillis, false, 4, null));
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (timeMillis - next.getTime() <= 1000) {
                break;
            }
            Log.v("LogChecker", "remove out date tagCache: " + next.getTag() + "--> " + next.getTime());
            it.remove();
        }
        HashMap map = new HashMap();
        int i = 0;
        for (a aVar : tagCache) {
            if (!aVar.getNotified()) {
                i++;
                String tag2 = aVar.getTag();
                final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.v0b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y0b.g((String) obj, (Integer) obj2);
                    }
                };
                map.compute(tag2, new BiFunction() { // from class: com.oplus.aiunit.vision.w0b
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj, Object obj2) {
                        return y0b.h(function2, obj, obj2);
                    }
                });
            }
        }
        if (i >= 200) {
            Set setEntrySet = map.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            List<Map.Entry> listSortedWith = CollectionsKt.sortedWith(setEntrySet, new b());
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
            for (Map.Entry entry : listSortedWith) {
                linkedHashMap.put((String) entry.getKey(), (Integer) entry.getValue());
            }
            Log.e("LogChecker", "not notified tag infos:" + linkedHashMap);
            if (((Number) CollectionsKt.first(linkedHashMap.values())).intValue() <= 20) {
                Log.e("LogChecker", "not notified tag infos max value is too small");
            }
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                String str = (String) key;
                Object value = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                Integer num = (Integer) value;
                if (arrayList.size() < 5) {
                    if (arrayList.size() != 0) {
                        sb.append("\n");
                    }
                    sb.append(str + ":" + num);
                    arrayList.add(str);
                }
            }
            int i2 = i();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strReplace$default = StringsKt.replace$default(string, "\n", "||", false, 4, (Object) null);
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            n(string2);
            m(strReplace$default, i2);
            pqc.c().a("type", "LogChecker").a(NotificationCompat.CATEGORY_MESSAGE, strReplace$default).b();
            for (a aVar2 : tagCache) {
                if (!aVar2.getNotified()) {
                    aVar2.d(arrayList.contains(aVar2.getTag()));
                }
            }
        }
        Log.i("LogChecker", "cost: " + (SystemClock.elapsedRealtime() - timeMillis));
    }

    public final int i() {
        return notificationId.getAndIncrement();
    }

    public final Handler j() {
        return (Handler) workHandler.getValue();
    }

    public final void m(String contentText, int id) {
        String strA = c0f.a();
        String packageName = jf8.a().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String str = "LogChecker" + StringsKt.replace$default(strA, packageName, "", false, 4, (Object) null);
        Context contextA = jf8.a();
        if (ContextCompat.checkSelfPermission(contextA, "android.permission.POST_NOTIFICATIONS") != 0) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(contextA);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        if (notificationManagerCompatFrom.getNotificationChannel(str) == null) {
            NotificationChannelCompat.Builder builder = new NotificationChannelCompat.Builder(str, 3);
            builder.setName(str);
            notificationManagerCompatFrom.createNotificationChannel(builder.build());
        }
        Notification notificationBuild = new Notification.Builder(contextA, str).setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle("LogChecker").setContentText(contentText).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        notificationManagerCompatFrom.notify(str, id, notificationBuild);
    }

    public final void n(final String text) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.x0b
            @Override // java.lang.Runnable
            public final void run() {
                y0b.o(text);
            }
        });
    }
}
