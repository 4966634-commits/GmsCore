package com.heytap.health.international.firebase.message;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.heytap.health.firebase.FirebaseApi;
import com.heytap.health.international.firebase.message.FirebaseApiImpl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/firebase/router/path/fcm")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/international/firebase/message/FirebaseApiImpl;", "Lcom/heytap/health/firebase/FirebaseApi;", "<init>", "()V", "", "topic", "cache", "", "n1", "(Ljava/lang/String;Ljava/lang/String;)V", "u", "name", "Landroid/os/Bundle;", "param", "e4", "(Ljava/lang/String;Landroid/os/Bundle;)V", "D2", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "Lcom/google/firebase/analytics/FirebaseAnalytics;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FirebaseApiImpl implements FirebaseApi {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public FirebaseAnalytics firebaseAnalytics;

    public static final String f4() {
        String str = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void g4(String str, nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.c("FirebaseApiImpl", "unsubscribeFromTopic topic " + str + ", isSuccessful " + it.p());
    }

    public static final void h4(String str, String str2, nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.c("FirebaseApiImpl", "subscribeToTopic topic " + str + ", isSuccessful " + it.p());
        if (it.p()) {
            hnh.m("firebase_sp").B(str2, str);
        }
    }

    public static final void i4(String str, String str2, nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.c("FirebaseApiImpl", "unsubscribeFromTopic topic " + str + ", isSuccessful " + it.p());
        if (it.p()) {
            hnh.m("firebase_sp").H(str2);
        }
    }

    @Override // com.heytap.health.firebase.FirebaseApi
    public void D2(@NotNull String name, @Nullable Bundle param) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = f4() + "_" + name;
        boolean zH = hnh.m("firebase_sp").h(str, false);
        f2b.c("FirebaseApiImpl", "logEventOnceOneday() called with: k = " + str + ", param = " + param + ", logged = " + zH);
        if (zH) {
            return;
        }
        e4(name, param);
        hnh.m("firebase_sp").D(str, true);
    }

    public void e4(@NotNull String name, @Nullable Bundle param) {
        Intrinsics.checkNotNullParameter(name, "name");
        f2b.c("FirebaseApiImpl", "logEvent() called with: name = " + name + ", param = " + param);
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a(name, param);
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
        if (context != null) {
            this.firebaseAnalytics = context instanceof Application ? FirebaseAnalytics.getInstance(context) : FirebaseAnalytics.getInstance(context.getApplicationContext());
        }
    }

    @Override // com.heytap.health.firebase.FirebaseApi
    public void n1(@NotNull final String topic, @NotNull final String cache) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(cache, "cache");
        f2b.c("FirebaseApiImpl", "registerTopic() called with: topic = " + topic + ", cache = " + cache);
        if (TextUtils.isEmpty(topic)) {
            return;
        }
        final String strT = hnh.m("firebase_sp").t(cache);
        if (Intrinsics.areEqual(strT, topic)) {
            return;
        }
        if (!TextUtils.isEmpty(strT)) {
            FirebaseMessaging.t().M(strT).b(new lfd() { // from class: com.oplus.aiunit.vision.ir7
                @Override // com.oplus.aiunit.vision.lfd
                public final void onComplete(nkm nkmVar) {
                    FirebaseApiImpl.g4(strT, nkmVar);
                }
            });
        }
        FirebaseMessaging.t().J(topic).b(new lfd() { // from class: com.oplus.aiunit.vision.jr7
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                FirebaseApiImpl.h4(topic, cache, nkmVar);
            }
        });
    }

    @Override // com.heytap.health.firebase.FirebaseApi
    public void u(@NotNull final String topic, @NotNull final String cache) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(cache, "cache");
        f2b.c("FirebaseApiImpl", "unregisterTopic() called with: topic = " + topic + ", cacheKey = " + cache);
        if (TextUtils.isEmpty(topic)) {
            return;
        }
        FirebaseMessaging.t().M(topic).b(new lfd() { // from class: com.oplus.aiunit.vision.kr7
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                FirebaseApiImpl.i4(topic, cache, nkmVar);
            }
        });
    }
}
