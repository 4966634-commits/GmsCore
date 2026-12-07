package com.heytap.sports.service;

import android.content.Context;
import android.location.Location;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.services.PhoneSportDataService;
import com.oplus.aiunit.vision.ege;
import com.oplus.aiunit.vision.g8k;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.vyk;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/PhoneSportDataService")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/heytap/sports/service/PhoneSportDataServiceImpl;", "Lcom/heytap/health/sport/services/PhoneSportDataService;", "Lcom/oplus/aiunit/vision/g8k$b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ege;", "observer", "", "B0", "(Lcom/oplus/aiunit/vision/ege;)V", "b3", "O1", "", "duration", "Lcom/oplus/aiunit/vision/vyk;", "data", "B3", "(ILcom/oplus/aiunit/vision/vyk;)V", "seconds", "q7", "(I)V", "Landroid/location/Location;", "location", "o7", "(Landroid/location/Location;)V", "J2", "Q8", "L5", "I9", "statusLevel", "onGpsStatusChanged", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/uyk;", "R", "(Lcom/oplus/aiunit/vision/uyk;)V", "Ljava/util/concurrent/CopyOnWriteArraySet;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/concurrent/CopyOnWriteArraySet;", "observers", "j", "Lcom/oplus/aiunit/vision/uyk;", "latestData", "k", "I", "latestPaceSeconds", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportDataServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportDataServiceImpl.kt\ncom/heytap/sports/service/PhoneSportDataServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1#2:74\n1869#3,2:75\n*S KotlinDebug\n*F\n+ 1 PhoneSportDataServiceImpl.kt\ncom/heytap/sports/service/PhoneSportDataServiceImpl\n*L\n62#1:75,2\n*E\n"})
/* loaded from: classes7.dex */
public final class PhoneSportDataServiceImpl implements PhoneSportDataService, g8k.b {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArraySet<ege> observers = new CopyOnWriteArraySet<>();

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public volatile uyk latestData;

    /* renamed from: k, reason: from kotlin metadata */
    public volatile int latestPaceSeconds;

    @Override // com.heytap.health.sport.services.PhoneSportDataService
    public void B0(@NotNull ege observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        boolean zIsEmpty = this.observers.isEmpty();
        this.observers.add(observer);
        if (zIsEmpty) {
            g8k.INSTANCE.a().addSportDataChangeListener(this);
        }
        uyk uykVar = this.latestData;
        if (uykVar != null) {
            observer.a(uykVar, this.latestPaceSeconds);
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void B3(int duration, @Nullable vyk data) {
        if (data == null) {
            return;
        }
        uyk uykVar = new uyk(data.d(), data.b(), data.a(), data.e(), 0, 0, 0, duration, 112, null);
        this.latestData = uykVar;
        R(uykVar);
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void I9() {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void J2() {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void L5() {
    }

    @Override // com.heytap.health.sport.services.PhoneSportDataService
    public void O1() {
        uyk uykVar = this.latestData;
        if (uykVar != null) {
            R(uykVar);
        }
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void Q8() {
    }

    public final void R(uyk data) {
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            ((ege) it.next()).a(data, this.latestPaceSeconds);
        }
    }

    @Override // com.heytap.health.sport.services.PhoneSportDataService
    public void b3(@NotNull ege observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.remove(observer);
        if (this.observers.isEmpty()) {
            g8k.INSTANCE.a().removeSportDataChangeListener(this);
            this.latestData = null;
            this.latestPaceSeconds = 0;
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void o7(@Nullable Location location) {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void onGpsStatusChanged(int statusLevel) {
    }

    @Override // com.oplus.aiunit.vision.g8k.b
    public void q7(int seconds) {
        this.latestPaceSeconds = seconds;
        uyk uykVar = this.latestData;
        if (uykVar != null) {
            R(uykVar);
        }
    }
}
