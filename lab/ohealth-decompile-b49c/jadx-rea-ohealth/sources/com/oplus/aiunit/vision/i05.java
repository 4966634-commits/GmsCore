package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0018R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\r\u0010\u0018R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00148\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\"\u0010\u0018R\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u00148\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0005\u0010\u0018R#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00148\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001d\u0010\u0018R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u00140\u00148\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/i05;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "getHasInit", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", "hasInit", "", "b", "D", CmcdData.STREAMING_FORMAT_HLS, "()D", "j", "(D)V", "totalDistance", "", "Lcom/google/android/gms/maps/model/LatLng;", "c", "Ljava/util/List;", "()Ljava/util/List;", "latLngList", "d", "g", "stateList", "e", "f", "speedList", "kmLatLngList", "", "getKmTimestampList", "kmTimestampList", "Landroid/graphics/Bitmap;", "kmIcons", "polylineLatLngList", "", "polylineColorList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class i05 {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean hasInit;

    /* renamed from: b, reason: from kotlin metadata */
    public double totalDistance;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<LatLng> latLngList = new ArrayList();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<Boolean> stateList = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<Double> speedList = new ArrayList();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<LatLng> kmLatLngList = new ArrayList();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<Long> kmTimestampList = new ArrayList();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<Bitmap> kmIcons = new ArrayList();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<List<LatLng>> polylineLatLngList = new ArrayList();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<List<Integer>> polylineColorList = new ArrayList();

    @NotNull
    public final List<Bitmap> a() {
        return this.kmIcons;
    }

    @NotNull
    public final List<LatLng> b() {
        return this.kmLatLngList;
    }

    @NotNull
    public final List<LatLng> c() {
        return this.latLngList;
    }

    @NotNull
    public final List<List<Integer>> d() {
        return this.polylineColorList;
    }

    @NotNull
    public final List<List<LatLng>> e() {
        return this.polylineLatLngList;
    }

    @NotNull
    public final List<Double> f() {
        return this.speedList;
    }

    @NotNull
    public final List<Boolean> g() {
        return this.stateList;
    }

    /* renamed from: h, reason: from getter */
    public final double getTotalDistance() {
        return this.totalDistance;
    }

    public final void i(boolean z) {
        this.hasInit = z;
    }

    public final void j(double d) {
        this.totalDistance = d;
    }
}
