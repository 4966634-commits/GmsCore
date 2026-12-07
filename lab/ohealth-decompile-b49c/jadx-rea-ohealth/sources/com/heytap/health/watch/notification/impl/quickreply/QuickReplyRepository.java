package com.heytap.health.watch.notification.impl.quickreply;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.quickreply.b;
import com.oplus.aiunit.vision.c8f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001a2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00180\n¢\u0006\u0004\b\u001a\u0010\tJ\u0015\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010 J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0014J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b&\u0010\tJ\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b'\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(¨\u0006)"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository;", "", "", "deviceMac", "<init>", "(Ljava/lang/String;)V", "", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "c", "()Ljava/util/List;", "", "items", "", "n", "(Ljava/util/List;)V", "", "f", "()J", "d", "o", "()V", "", "k", "()Z", "Lkotlin/Pair;", "", "b", "termId", "e", "(I)Ljava/lang/String;", "json", "j", "(Ljava/lang/String;)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;)Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickReplyRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickReplyRepository.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1573#2:129\n1604#2,4:130\n295#2,2:134\n*S KotlinDebug\n*F\n+ 1 QuickReplyRepository.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository\n*L\n94#1:129\n94#1:130,4\n123#1:134,2\n*E\n"})
/* loaded from: classes2.dex */
public final class QuickReplyRepository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String deviceMac;

    public QuickReplyRepository(@NotNull String deviceMac) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        this.deviceMac = deviceMac;
    }

    public final List<QuickReplyItem> a() {
        List<Pair<Integer, Integer>> listB = b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        int i = 0;
        for (Object obj : listB) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new QuickReplyItem(System.currentTimeMillis() + i, 0, ((Number) ((Pair) obj).component1()).intValue(), null, 8, null));
            i = i2;
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    @NotNull
    public final List<Pair<Integer, Integer>> b() {
        return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(1, Integer.valueOf(R$string.notification_quick_reply_default_1)), TuplesKt.to(2, Integer.valueOf(R$string.notification_quick_reply_default_2)), TuplesKt.to(3, Integer.valueOf(R$string.notification_quick_reply_default_3)), TuplesKt.to(4, Integer.valueOf(R$string.notification_quick_reply_default_4)), TuplesKt.to(5, Integer.valueOf(R$string.notification_quick_reply_default_5)), TuplesKt.to(6, Integer.valueOf(R$string.notification_quick_reply_default_6_new)), TuplesKt.to(7, Integer.valueOf(R$string.notification_quick_reply_default_7_new)), TuplesKt.to(8, Integer.valueOf(R$string.notification_quick_reply_default_8))});
    }

    @NotNull
    public final List<QuickReplyItem> c() {
        String strA = c8f.a(this.deviceMac, "");
        Intrinsics.checkNotNull(strA);
        if (strA.length() != 0) {
            return c8f.f(this.deviceMac, false) ? l(strA) : j(strA);
        }
        List<QuickReplyItem> listH = h();
        i();
        return listH;
    }

    public final long d() {
        return c8f.c(this.deviceMac, -1L);
    }

    @NotNull
    public final String e(int termId) {
        Object next;
        Iterator<T> it = b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Number) ((Pair) next).getFirst()).intValue() == termId) {
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair == null) {
            return "";
        }
        String string = jf8.a().getString(((Number) pair.getSecond()).intValue());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final long f() {
        return c8f.g(this.deviceMac, 0L);
    }

    public final void g() {
        c8f.o(this.deviceMac, f() + 1);
    }

    public final List<QuickReplyItem> h() {
        List<QuickReplyItem> listA = a();
        c8f.i(this.deviceMac, GsonUtil.e(listA));
        c8f.o(this.deviceMac, 1L);
        c8f.k(this.deviceMac, 0L);
        return listA;
    }

    public final void i() {
        c8f.m(this.deviceMac, true);
    }

    public final List<QuickReplyItem> j(String json) {
        b bVarE;
        List<QuickReplyItem> listM;
        try {
            bVarE = a.a.e(json);
        } catch (Exception e) {
            f2b.v("NTF_QuickReplyRepo", "migrate obfuscated json failed: " + e.getMessage());
            bVarE = b.c.a;
        }
        if (bVarE instanceof b.KeepAsIs) {
            listM = CollectionsKt.toMutableList((Collection) ((b.KeepAsIs) bVarE).a());
        } else if (bVarE instanceof b.Rewritten) {
            b.Rewritten rewritten = (b.Rewritten) bVarE;
            f2b.o("NTF_QuickReplyRepo", "rewrote obfuscated quick reply json, size=" + rewritten.a().size());
            listM = m(rewritten.a());
        } else {
            if (!Intrinsics.areEqual(bVarE, b.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            f2b.o("NTF_QuickReplyRepo", "obfuscated quick reply json unrecoverable, reset defaults");
            listM = m(a());
        }
        i();
        return listM;
    }

    public final boolean k() {
        return f() != d();
    }

    public final List<QuickReplyItem> l(String json) {
        try {
            List<QuickReplyItem> list = (List) GsonUtil.b(json, new TypeToken<List<QuickReplyItem>>() { // from class: com.heytap.health.watch.notification.impl.quickreply.QuickReplyRepository$parseItems$type$1
            }.getType());
            return list == null ? h() : list;
        } catch (Exception unused) {
            return this.h();
        }
    }

    public final List<QuickReplyItem> m(List<QuickReplyItem> items) {
        List<QuickReplyItem> mutableList = CollectionsKt.toMutableList((Collection) items);
        c8f.i(this.deviceMac, GsonUtil.e(mutableList));
        g();
        return mutableList;
    }

    public final void n(@NotNull List<QuickReplyItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        c8f.i(this.deviceMac, GsonUtil.e(items));
        g();
    }

    public final void o() {
        c8f.k(this.deviceMac, f());
    }
}
