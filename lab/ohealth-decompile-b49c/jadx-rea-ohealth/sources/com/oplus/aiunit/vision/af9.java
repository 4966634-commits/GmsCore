package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.xx9;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 2)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b'\u0018\u0000 \n*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001\fB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/af9;", "Lcom/oplus/aiunit/vision/xx9;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/gw2;", "Lcom/oplus/aiunit/vision/xx2;", "", "priority", "<init>", "(I)V", "", "c", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "()I", "b", "e", "viewType", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class af9<T extends xx9> implements gw2, xx2<T> {

    @NotNull
    public static final AtomicInteger d = new AtomicInteger(1);

    /* renamed from: a, reason: from kotlin metadata */
    public final int priority;

    /* renamed from: b, reason: from kotlin metadata */
    public final int viewType = d.getAndIncrement();

    public af9(int i) {
        this.priority = i;
    }

    public boolean c() {
        return true;
    }

    /* renamed from: d, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* renamed from: e, reason: from getter */
    public final int getViewType() {
        return this.viewType;
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void k(boolean z) {
        super.k(z);
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onPause() {
        super.onPause();
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onRefresh() {
        super.onRefresh();
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onResume() {
        super.onResume();
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onStart() {
        super.onStart();
    }

    @Override // com.oplus.aiunit.vision.gw2
    public void onStop() {
        super.onStop();
    }
}
