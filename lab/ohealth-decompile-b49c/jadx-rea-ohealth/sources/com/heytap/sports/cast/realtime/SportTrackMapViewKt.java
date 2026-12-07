package com.heytap.sports.cast.realtime;

import android.content.Context;
import android.os.Bundle;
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
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.maps.MapView;
import com.heytap.sports.cast.realtime.SportTrackMapViewKt;
import com.oplus.aiunit.vision.CastTrackPoint;
import com.oplus.aiunit.vision.SportTrackMarkerEndpoints;
import com.oplus.aiunit.vision.rvk;
import com.oplus.aiunit.vision.yfd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "Lcom/oplus/aiunit/vision/h13;", "trackPoints", "", "cameraFitToken", "Landroidx/compose/ui/Modifier;", "modifier", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "sourcePoints", "Lcom/oplus/aiunit/vision/awk;", "y", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/awk;", "x", "(Ljava/util/List;)Ljava/util/List;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportTrackMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportTrackMapView.kt\ncom/heytap/sports/cast/realtime/SportTrackMapViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,492:1\n77#2:493\n77#2:494\n1225#3,6:495\n1225#3,3:501\n1228#3,3:505\n1225#3,6:508\n1225#3,6:514\n1225#3,6:520\n1225#3,6:526\n1#4:504\n295#5,2:532\n388#5,7:534\n827#5:541\n855#5,2:542\n64#6,5:544\n*S KotlinDebug\n*F\n+ 1 SportTrackMapView.kt\ncom/heytap/sports/cast/realtime/SportTrackMapViewKt\n*L\n53#1:493\n54#1:494\n55#1:495,6\n61#1:501,3\n61#1:505,3\n65#1:508,6\n67#1:514,6\n136#1:520,6\n137#1:526,6\n174#1:532,2\n178#1:534,7\n193#1:541\n193#1:542,2\n123#1:544,5\n*E\n"})
/* loaded from: classes7.dex */
public final class SportTrackMapViewKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@NotNull final List<CastTrackPoint> trackPoints, int i, @Nullable Modifier modifier, @Nullable Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        Object objRememberedValue;
        Composer.Companion companion;
        boolean zChanged;
        final int i8;
        final int i9;
        final Modifier modifier3;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(trackPoints, "trackPoints");
        Composer composerStartRestartGroup = composer.startRestartGroup(-349191205);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(trackPoints) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 32 : 16;
            }
            i6 = i3 & 4;
            if (i6 != 0) {
                if ((i2 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
                    modifier2 = modifier;
                    i4 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
                }
                i7 = i4;
                if ((i7 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    i9 = i5;
                    modifier3 = modifier2;
                    composer2 = composerStartRestartGroup;
                } else {
                    int i11 = i10 == 0 ? 0 : i5;
                    Modifier modifier4 = i6 == 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-349191205, i7, -1, "com.heytap.sports.cast.realtime.SportTrackMapView (SportTrackMapView.kt:51)");
                    }
                    final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                    final Lifecycle lifecycle = ((LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue == companion.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue;
                    final com.google.android.gms.maps.a aVar = (com.google.android.gms.maps.a) mutableState.getValue();
                    zChanged = composerStartRestartGroup.changed(context);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        Object obj = objRememberedValue2;
                        if (objRememberedValue2 == companion.getEmpty()) {
                            MapView mapView = new MapView(context);
                            mapView.b(new Bundle());
                            composerStartRestartGroup.updateRememberedValue(mapView);
                            obj = mapView;
                        }
                        final MapView mapView2 = (MapView) obj;
                        boolean zChanged2 = composerStartRestartGroup.changed(mapView2);
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new rvk();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final rvk rvkVar = (rvk) objRememberedValue3;
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(mapView2) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changedInstance(rvkVar);
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.svk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return SportTrackMapViewKt.o(lifecycle, mapView2, mutableState, rvkVar, (DisposableEffectScope) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        EffectsKt.DisposableEffect(lifecycle, mapView2, rvkVar, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                        Composer composer3 = composerStartRestartGroup;
                        boolean zChangedInstance2 = composer3.changedInstance(mapView2);
                        Object objRememberedValue5 = composer3.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue5 == companion.getEmpty()) {
                            objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.tvk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return SportTrackMapViewKt.j(mapView2, (Context) obj2);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue5);
                        }
                        Function1 function1 = (Function1) objRememberedValue5;
                        boolean zChangedInstance3 = ((i7 & 112) == 32) | composer3.changedInstance(aVar) | composer3.changedInstance(rvkVar) | composer3.changedInstance(context) | composer3.changedInstance(trackPoints);
                        Object objRememberedValue6 = composer3.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue6 == companion.getEmpty()) {
                            i8 = i11;
                            Function1 function12 = new Function1() { // from class: com.oplus.aiunit.vision.uvk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return SportTrackMapViewKt.k(aVar, rvkVar, context, trackPoints, i8, (MapView) obj2);
                                }
                            };
                            composer3.updateRememberedValue(function12);
                            objRememberedValue6 = function12;
                        } else {
                            i8 = i11;
                        }
                        Modifier modifier5 = modifier4;
                        AndroidView_androidKt.AndroidView(function1, modifier5, (Function1) objRememberedValue6, composer3, (i7 >> 3) & 112, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i9 = i8;
                        modifier3 = modifier5;
                        composer2 = composer3;
                    }
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.vvk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return SportTrackMapViewKt.n(trackPoints, i9, modifier3, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i4 |= RendererCapabilities.DECODER_SUPPORT_MASK;
            modifier2 = modifier;
            i7 = i4;
            if ((i7 & 147) == 146) {
                if (i10 == 0) {
                }
                if (i6 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                }
                final Context context2 = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                final Lifecycle lifecycle2 = ((LifecycleOwner) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue == companion.getEmpty()) {
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue;
                final com.google.android.gms.maps.a aVar2 = (com.google.android.gms.maps.a) mutableState2.getValue();
                zChanged = composerStartRestartGroup.changed(context2);
                Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
            }
        }
        i5 = i;
        i6 = i3 & 4;
        if (i6 != 0) {
        }
        modifier2 = modifier;
        i7 = i4;
        if ((i7 & 147) == 146) {
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
        }
    }

    public static final MapView j(MapView mapView, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mapView;
    }

    public static final Unit k(final com.google.android.gms.maps.a aVar, final rvk rvkVar, final Context context, final List list, final int i, final MapView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.yvk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportTrackMapViewKt.l(view, aVar, rvkVar, context, list, i);
            }
        };
        function0.invoke();
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            view.post(new Runnable() { // from class: com.oplus.aiunit.vision.zvk
                @Override // java.lang.Runnable
                public final void run() {
                    SportTrackMapViewKt.m(function0);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit l(MapView mapView, com.google.android.gms.maps.a aVar, rvk rvkVar, Context context, List list, int i) {
        if (mapView.isAttachedToWindow() && aVar != null) {
            rvkVar.g(aVar, context, list, i, mapView.getWidth(), mapView.getHeight());
        }
        return Unit.INSTANCE;
    }

    public static final void m(Function0 function0) {
        function0.invoke();
    }

    public static final Unit n(List list, int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        i(list, i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final DisposableEffectResult o(final Lifecycle lifecycle, final MapView mapView, final MutableState mutableState, final rvk rvkVar, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.oplus.aiunit.vision.wvk
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                SportTrackMapViewKt.p(booleanRef2, mapView, booleanRef3, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
            t(booleanRef2, mapView);
        }
        if (lifecycle.getState().isAtLeast(Lifecycle.State.RESUMED)) {
            s(booleanRef3, mapView);
        }
        mapView.a(new yfd() { // from class: com.oplus.aiunit.vision.xvk
            @Override // com.oplus.aiunit.vision.yfd
            public final void b(com.google.android.gms.maps.a aVar) {
                SportTrackMapViewKt.q(booleanRef, mutableState, aVar);
            }
        });
        return new DisposableEffectResult() { // from class: com.heytap.sports.cast.realtime.SportTrackMapViewKt$SportTrackMapView$lambda$8$lambda$7$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                booleanRef.element = true;
                lifecycle.removeObserver(lifecycleEventObserver);
                mutableState.setValue(null);
                rvkVar.c();
                SportTrackMapViewKt.r(booleanRef3, mapView);
                SportTrackMapViewKt.u(booleanRef2, mapView);
                mapView.c();
            }
        };
    }

    public static final void p(Ref.BooleanRef booleanRef, MapView mapView, Ref.BooleanRef booleanRef2, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = a.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            t(booleanRef, mapView);
            return;
        }
        if (i == 2) {
            t(booleanRef, mapView);
            s(booleanRef2, mapView);
        } else if (i == 3) {
            r(booleanRef2, mapView);
        } else {
            if (i != 4) {
                return;
            }
            r(booleanRef2, mapView);
            u(booleanRef, mapView);
        }
    }

    public static final void q(Ref.BooleanRef booleanRef, MutableState mutableState, com.google.android.gms.maps.a map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (booleanRef.element) {
            return;
        }
        mutableState.setValue(map);
    }

    public static final void r(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            mapView.d();
            booleanRef.element = false;
        }
    }

    public static final void s(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            return;
        }
        mapView.e();
        booleanRef.element = true;
    }

    public static final void t(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            return;
        }
        mapView.g();
        booleanRef.element = true;
    }

    public static final void u(Ref.BooleanRef booleanRef, MapView mapView) {
        if (booleanRef.element) {
            mapView.h();
            booleanRef.element = false;
        }
    }

    @NotNull
    public static final List<CastTrackPoint> x(@NotNull List<CastTrackPoint> sourcePoints) {
        Intrinsics.checkNotNullParameter(sourcePoints, "sourcePoints");
        ArrayList arrayList = new ArrayList();
        for (Object obj : sourcePoints) {
            CastTrackPoint castTrackPoint = (CastTrackPoint) obj;
            if (castTrackPoint.getLatitudeWgs84() != AudioStats.AUDIO_AMPLITUDE_NONE || castTrackPoint.getLongitudeWgs84() != AudioStats.AUDIO_AMPLITUDE_NONE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final SportTrackMarkerEndpoints y(@NotNull List<CastTrackPoint> sourcePoints) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(sourcePoints, "sourcePoints");
        CastTrackPoint castTrackPoint = null;
        if (sourcePoints.isEmpty()) {
            return null;
        }
        if (sourcePoints.size() > 1) {
            Iterator<T> it = sourcePoints.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!((CastTrackPoint) next).getPaused()) {
                    castTrackPoint = next;
                    break;
                }
            }
            castTrackPoint = castTrackPoint;
            if (castTrackPoint == null) {
                castTrackPoint = (CastTrackPoint) CollectionsKt.first((List) sourcePoints);
            }
        }
        ListIterator<CastTrackPoint> listIterator = sourcePoints.listIterator(sourcePoints.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (!listIterator.previous().getPaused()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        return new SportTrackMarkerEndpoints(castTrackPoint, sourcePoints.get(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(iNextIndex, 0) + 1, CollectionsKt.getLastIndex(sourcePoints))));
    }
}
