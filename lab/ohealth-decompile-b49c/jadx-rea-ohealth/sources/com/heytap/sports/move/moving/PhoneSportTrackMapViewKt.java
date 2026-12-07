package com.heytap.sports.move.moving;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.sport.location.ILocationSource;
import com.heytap.sports.R$color;
import com.heytap.sports.map.model.TrackPoint;
import com.heytap.sports.move.moving.PhoneSportTrackMapViewKt;
import com.oplus.aiunit.vision.bie;
import com.oplus.aiunit.vision.g8k;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.j0b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.rs9;
import com.oplus.aiunit.vision.vyk;
import com.oplus.aiunit.vision.yfd;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0015²\u0006\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/MapView;", ExifInterface.LONGITUDE_EAST, "(Landroid/content/Context;)Lcom/google/android/gms/maps/MapView;", "", "latitude", "longitude", "", UserInfo.SEX_FEMALE, "(DD)Z", "", "Lcom/heytap/sports/map/model/TrackPoint;", "trackPoints", "Landroid/location/Location;", "currentLocation", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportTrackMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportTrackMapView.kt\ncom/heytap/sports/move/moving/PhoneSportTrackMapViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,288:1\n77#2:289\n77#2:290\n1225#3,6:291\n1225#3,6:297\n1225#3,6:303\n1225#3,6:309\n1225#3,6:315\n1225#3,6:321\n1225#3,6:327\n1225#3,6:333\n81#4:339\n107#4,2:340\n81#4:342\n107#4,2:343\n64#5,5:345\n*S KotlinDebug\n*F\n+ 1 PhoneSportTrackMapView.kt\ncom/heytap/sports/move/moving/PhoneSportTrackMapViewKt\n*L\n44#1:289\n45#1:290\n46#1:291,6\n47#1:297,6\n48#1:303,6\n49#1:309,6\n50#1:315,6\n55#1:321,6\n150#1:327,6\n151#1:333,6\n47#1:339\n47#1:340,2\n48#1:342\n48#1:343,2\n135#1:345,5\n*E\n"})
/* loaded from: classes7.dex */
public final class PhoneSportTrackMapViewKt {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/move/moving/PhoneSportTrackMapViewKt$a", "Lcom/oplus/aiunit/vision/rs9;", "Landroid/location/Location;", "location", "", "b", "(Landroid/location/Location;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements rs9<Location> {
        public final /* synthetic */ MutableState<Location> a;

        public a(MutableState<Location> mutableState) {
            this.a = mutableState;
        }

        @Override // com.oplus.aiunit.vision.rs9
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Location location) {
            if (location != null) {
                PhoneSportTrackMapViewKt.y(this.a, location);
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"com/heytap/sports/move/moving/PhoneSportTrackMapViewKt$b", "Lcom/oplus/aiunit/vision/g8k$b;", "", "duration", "Lcom/oplus/aiunit/vision/vyk;", "data", "", "B3", "(ILcom/oplus/aiunit/vision/vyk;)V", "Landroid/location/Location;", "location", "o7", "(Landroid/location/Location;)V", "seconds", "q7", "(I)V", "J2", "()V", "Q8", "L5", "I9", "statusLevel", "onGpsStatusChanged", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements g8k.b {
        public final /* synthetic */ g8k i;
        public final /* synthetic */ MutableState<List<TrackPoint>> j;
        public final /* synthetic */ MutableState<Location> k;

        public b(g8k g8kVar, MutableState<List<TrackPoint>> mutableState, MutableState<Location> mutableState2) {
            this.i = g8kVar;
            this.j = mutableState;
            this.k = mutableState2;
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void B3(int duration, vyk data) {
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

        @Override // com.oplus.aiunit.vision.g8k.b
        public void Q8() {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void o7(Location location) {
            PhoneSportTrackMapViewKt.w(this.j, new ArrayList(this.i.a0()));
            if (location != null) {
                PhoneSportTrackMapViewKt.y(this.k, location);
            }
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void onGpsStatusChanged(int statusLevel) {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void q7(int seconds) {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final MapView E(Context context) {
        MapView mapView;
        String strU = hnh.l().u("home_rank_latitude", GLUtils.VERSION_UNKNOWN);
        Intrinsics.checkNotNullExpressionValue(strU, "getString(...)");
        Double doubleOrNull = StringsKt.toDoubleOrNull(strU);
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        double dDoubleValue2 = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        String strU2 = hnh.l().u("home_rank_longtitude", GLUtils.VERSION_UNKNOWN);
        Intrinsics.checkNotNullExpressionValue(strU2, "getString(...)");
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(strU2);
        if (doubleOrNull2 != null) {
            dDoubleValue = doubleOrNull2.doubleValue();
        }
        if (F(dDoubleValue2, dDoubleValue)) {
            GoogleMapOptions googleMapOptionsCamera = new GoogleMapOptions().camera(new CameraPosition(new LatLng(dDoubleValue2, dDoubleValue), 16.0f, 0.0f, 0.0f));
            Intrinsics.checkNotNullExpressionValue(googleMapOptionsCamera, "camera(...)");
            mapView = new MapView(context, googleMapOptionsCamera);
        } else {
            mapView = new MapView(context);
        }
        int i = R$color.sports_mapview_default_bg_color;
        mapView.setBackgroundColor(context.getColor(i));
        mapView.b(new Bundle());
        if (ml0.o(context)) {
            View view = new View(context);
            view.setId(View.generateViewId());
            view.setBackgroundColor(context.getColor(i));
            mapView.addView(view);
            mapView.setTag(view);
        }
        return mapView;
    }

    public static final boolean F(double d, double d2) {
        return d > 1.0d && d2 > 1.0d;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final void i(@Nullable Modifier modifier, @Nullable Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final bie bieVar;
        final Modifier modifier3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1199650181);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            composer2 = composerStartRestartGroup;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1199650181, i3, -1, "com.heytap.sports.move.moving.PhoneSportTrackMapView (PhoneSportTrackMapView.kt:42)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final Lifecycle lifecycle = ((LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            boolean zChanged = composerStartRestartGroup.changed(context);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = E(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MapView mapView = (MapView) objRememberedValue4;
            boolean zChanged2 = composerStartRestartGroup.changed(mapView);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new bie();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            bie bieVar2 = (bie) objRememberedValue5;
            final com.google.android.gms.maps.a aVar = (com.google.android.gms.maps.a) mutableState.getValue();
            final List<TrackPoint> listR = r(mutableState2);
            final Location locationX = x(mutableState3);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(mapView) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(bieVar2);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == companion.getEmpty()) {
                bieVar = bieVar2;
                Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.cie
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhoneSportTrackMapViewKt.j(lifecycle, mapView, mutableState, mutableState2, mutableState3, bieVar, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue6 = function1;
            } else {
                bieVar = bieVar2;
            }
            final bie bieVar3 = bieVar;
            EffectsKt.DisposableEffect(lifecycle, mapView, bieVar3, (Function1) objRememberedValue6, composerStartRestartGroup, 0);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(mapView);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == companion.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.oplus.aiunit.vision.die
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhoneSportTrackMapViewKt.q(mapView, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function1 function12 = (Function1) objRememberedValue7;
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(aVar) | composerStartRestartGroup.changedInstance(bieVar3) | composerStartRestartGroup.changedInstance(listR) | composerStartRestartGroup.changedInstance(locationX);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue8 == companion.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.oplus.aiunit.vision.eie
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PhoneSportTrackMapViewKt.s(aVar, bieVar3, listR, locationX, (MapView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            modifier3 = modifier4;
            AndroidView_androidKt.AndroidView(function12, modifier3, (Function1) objRememberedValue8, composerStartRestartGroup, (i3 << 3) & 112, 0);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.fie
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhoneSportTrackMapViewKt.v(modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final DisposableEffectResult j(final Lifecycle lifecycle, final MapView mapView, final MutableState mutableState, MutableState mutableState2, MutableState mutableState3, final bie bieVar, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.iie
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                PhoneSportTrackMapViewKt.l(booleanRef2, mapView, booleanRef3, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            o(booleanRef2, mapView);
        }
        if (lifecycle.getState().isAtLeast(Lifecycle.State.RESUMED)) {
            n(booleanRef3, mapView);
        }
        mapView.a(new yfd() { // from class: com.oplus.aiunit.vision.jie
            @Override // com.oplus.aiunit.vision.yfd
            public final void b(com.google.android.gms.maps.a aVar) {
                PhoneSportTrackMapViewKt.k(booleanRef, mutableState, aVar);
            }
        });
        final g8k g8kVarA = g8k.INSTANCE.a();
        w(mutableState2, new ArrayList(g8kVarA.a0()));
        final b bVar = new b(g8kVarA, mutableState2, mutableState3);
        g8kVarA.addSportDataChangeListener(bVar);
        final ILocationSource iLocationSourceB = j0b.a().b();
        final a aVar = new a(mutableState3);
        if (iLocationSourceB != null) {
            iLocationSourceB.N2(aVar);
        }
        return new DisposableEffectResult() { // from class: com.heytap.sports.move.moving.PhoneSportTrackMapViewKt$PhoneSportTrackMapView$lambda$13$lambda$12$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                booleanRef.element = true;
                lifecycle.removeObserver(lifecycleEventObserver);
                g8kVarA.removeSportDataChangeListener(bVar);
                ILocationSource iLocationSource = iLocationSourceB;
                if (iLocationSource != null) {
                    iLocationSource.M0(aVar);
                }
                mutableState.setValue(null);
                bieVar.b();
                PhoneSportTrackMapViewKt.m(booleanRef3, mapView);
                PhoneSportTrackMapViewKt.p(booleanRef2, mapView);
                mapView.c();
            }
        };
    }

    public static final void k(Ref.BooleanRef booleanRef, MutableState mutableState, com.google.android.gms.maps.a map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (booleanRef.element) {
            return;
        }
        mutableState.setValue(map);
    }

    public static final void l(Ref.BooleanRef booleanRef, MapView mapView, Ref.BooleanRef booleanRef2, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = c.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            o(booleanRef, mapView);
            return;
        }
        if (i == 2) {
            o(booleanRef, mapView);
            n(booleanRef2, mapView);
        } else if (i == 3) {
            m(booleanRef2, mapView);
        } else {
            if (i != 4) {
                return;
            }
            m(booleanRef2, mapView);
            p(booleanRef, mapView);
        }
    }

    public static final void m(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            mapView.d();
            booleanRef.element = false;
        }
    }

    public static final void n(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            return;
        }
        mapView.e();
        booleanRef.element = true;
    }

    public static final void o(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            return;
        }
        mapView.g();
        booleanRef.element = true;
    }

    public static final void p(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            mapView.h();
            booleanRef.element = false;
        }
    }

    public static final MapView q(MapView mapView, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mapView;
    }

    public static final List<TrackPoint> r(MutableState<List<TrackPoint>> mutableState) {
        return mutableState.getValue();
    }

    public static final Unit s(final com.google.android.gms.maps.a aVar, final bie bieVar, final List list, final Location location, final MapView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.gie
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneSportTrackMapViewKt.t(view, aVar, bieVar, list, location);
            }
        };
        function0.invoke();
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            view.post(new Runnable() { // from class: com.oplus.aiunit.vision.hie
                @Override // java.lang.Runnable
                public final void run() {
                    PhoneSportTrackMapViewKt.u(function0);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(MapView mapView, com.google.android.gms.maps.a aVar, bie bieVar, List list, Location location) {
        if (mapView.isAttachedToWindow() && aVar != null) {
            bieVar.f(aVar, mapView, list, location);
        }
        return Unit.INSTANCE;
    }

    public static final void u(Function0 function0) {
        function0.invoke();
    }

    public static final Unit v(Modifier modifier, int i, int i2, Composer composer, int i3) {
        i(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void w(MutableState<List<TrackPoint>> mutableState, List<? extends TrackPoint> list) {
        mutableState.setValue(list);
    }

    public static final Location x(MutableState<Location> mutableState) {
        return mutableState.getValue();
    }

    public static final void y(MutableState<Location> mutableState, Location location) {
        mutableState.setValue(location);
    }
}
