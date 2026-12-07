package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.ArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.TransferAction;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFaceEditingRequest;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.google.common.base.Optional;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatPreviewActivity;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003Q73B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b)\u0010 J\u0015\u0010*\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b*\u0010$J\u0015\u0010+\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b+\u0010(J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010\u0003J\r\u0010.\u001a\u00020\u000b¢\u0006\u0004\b.\u0010\u0003J\u0017\u00100\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\u0003R\u0018\u00105\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u001d068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020%068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020!068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0018\u0010@\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0018\u0010F\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?R\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010KR\u001e\u0010P\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010O¨\u0006R"}, d2 = {"Lcom/oplus/aiunit/vision/n4p;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lkotlin/Function1;", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "Lkotlin/ParameterName;", "name", "result", "", "callback", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_MANIFEST, "it", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "y", "(Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;)Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "C", "w", "u", "r", "j", CmcdData.STREAM_TYPE_LIVE, "()Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/n4p$a;", "onActiveListener", "addActiveChangedListener", "(Lcom/oplus/aiunit/vision/n4p$a;)V", "Lcom/oplus/aiunit/vision/n4p$b;", "onAvailableListener", "addAvailableChangedListener", "(Lcom/oplus/aiunit/vision/n4p$b;)V", "Lcom/oplus/aiunit/vision/n4p$c;", "onFavoriteListener", "addFavoriteChangedListener", "(Lcom/oplus/aiunit/vision/n4p$c;)V", "removeActiveListener", "removeAvailableListener", "removeFavoriteListener", "t", CmcdData.STREAMING_FORMAT_SS, "q", "dispose", "k", "(Lcom/google/android/libraries/wear/common/stream/StreamDisposable;)V", TtmlNode.TAG_P, "b", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel;", "activeWatchFacesModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "c", "Ljava/util/concurrent/CopyOnWriteArrayList;", "activeChangedListeners", "d", "favoriteChangedListeners", "e", "availableChangedListeners", "f", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "activeWatchFaceDispose", "g", "favoriteWatchFaceDispose", CmcdData.STREAMING_FORMAT_HLS, "availableWatchFaceDispose", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "editingRequestsDispose", "Lcom/oplus/aiunit/vision/up4$b;", "Lcom/oplus/aiunit/vision/up4$b;", "nodeStatusListener", "", "Z", "isEditingRequests", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "Ljava/util/List;", "latestFavoriteWatchFaces", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearOs4ApiManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOs4ApiManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4ApiManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1869#2,2:302\n1869#2,2:304\n1869#2,2:307\n1869#2,2:309\n1869#2,2:311\n1#3:306\n*S KotlinDebug\n*F\n+ 1 WearOs4ApiManager.kt\ncom/heytap/health/watch/watchface/datamanager/wearos4/WearOs4ApiManager\n*L\n49#1:302,2\n70#1:304,2\n197#1:307,2\n205#1:309,2\n213#1:311,2\n*E\n"})
/* loaded from: classes2.dex */
public final class n4p {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static WatchFacesModel activeWatchFacesModel;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static StreamDisposable activeWatchFaceDispose;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public static StreamDisposable favoriteWatchFaceDispose;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public static StreamDisposable availableWatchFaceDispose;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public static StreamDisposable editingRequestsDispose;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public static up4.b nodeStatusListener;

    /* renamed from: k, reason: from kotlin metadata */
    public static boolean isEditingRequests;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public static List<? extends FavoriteWatchFace> latestFavoriteWatchFaces;

    @NotNull
    public static final n4p a = new n4p();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static CopyOnWriteArrayList<a> activeChangedListeners = new CopyOnWriteArrayList<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static CopyOnWriteArrayList<c> favoriteChangedListeners = new CopyOnWriteArrayList<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static CopyOnWriteArrayList<b> availableChangedListeners = new CopyOnWriteArrayList<>();
    public static final int m = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/n4p$a;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFace", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(@NotNull FavoriteWatchFace favoriteWatchFace);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/n4p$b;", "", "", "Lcom/google/android/libraries/wear/companion/watchfaces/WatchFace;", "watchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull List<? extends WatchFace> watchFaces);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/n4p$c;", "", "", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "favoriteWatchFaces", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void a(@NotNull List<? extends FavoriteWatchFace> favoriteWatchFaces);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransferAction.values().length];
            try {
                iArr[TransferAction.ACTION_OPEN_EDITOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferAction.ACTION_OPEN_PHOTO_PICKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransferAction.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/n4p$e", "Lcom/oplus/aiunit/vision/up4$b;", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements up4.b {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;
        public final /* synthetic */ Function1<WatchFacesModel, Unit> k;
        public final /* synthetic */ Watch l;

        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, String str2, Function1<? super WatchFacesModel, Unit> function1, Watch watch) {
            this.i = str;
            this.j = str2;
            this.k = function1;
            this.l = watch;
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            hnp.a("WearOsApiManager", "onNodeStatusChanged " + d7b.a(node.getNodeId()) + " nodeStatus " + nodeStatus);
            if (TextUtils.equals(this.i, this.j) && TextUtils.equals(node.getNodeId(), this.j) && nodeStatus == mvc.l.e) {
                hnp.d("WearOsApiManager", "find device and get watchfaceModel.");
                this.k.invoke(this.l.getWatchFacesModel());
                up4.b bVar = n4p.nodeStatusListener;
                if (bVar != null) {
                    lo4.devicePrimary.wearOsNodeApi.a(bVar);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.l.e);
        }
    }

    public static final Unit A(SuccessOrFailure successOrFailure) {
        Intrinsics.checkNotNullParameter(successOrFailure, "successOrFailure");
        hnp.d("WearOsApiManager", "successOrFailure " + successOrFailure);
        return Unit.INSTANCE;
    }

    public static final Unit B(FavoriteWatchFace favoriteWatchFace, LiveWatchFaceEditor.PhotoSupportType photoSupportType) {
        Intrinsics.checkNotNullParameter(photoSupportType, "photoSupportType");
        hnp.d("WearOsApiManager", "photoSupportType " + photoSupportType);
        if (bt.j().b(PhotoFormatPreviewActivity.class) || !isEditingRequests) {
            hnp.d("WearOsApiManager", "current has exist photo format page or isEditingRequests is false and return.");
            return Unit.INSTANCE;
        }
        isEditingRequests = false;
        PhotoFormatPreviewActivity.INSTANCE.a(1, false, favoriteWatchFace.getFavoriteId(), photoSupportType);
        return Unit.INSTANCE;
    }

    public static final Unit D(List favoriteWatchFaces) {
        Intrinsics.checkNotNullParameter(favoriteWatchFaces, "favoriteWatchFaces");
        hnp.a("WearOsApiManager", "subscribeFavoriteChanged favoriteWatchFaces " + favoriteWatchFaces);
        latestFavoriteWatchFaces = favoriteWatchFaces;
        Iterator<T> it = favoriteChangedListeners.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(favoriteWatchFaces);
        }
        return Unit.INSTANCE;
    }

    public static final Unit F(WatchFacesModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        activeWatchFacesModel = it;
        a.m();
        return Unit.INSTANCE;
    }

    public static final Unit o(String str, Function1 function1, Result result) {
        Object zza = result.getZza();
        if (zza instanceof com.google.android.libraries.wear.common.result.zza) {
            zza = null;
        }
        List<Watch> list = (List) zza;
        if (list != null) {
            for (Watch watch : list) {
                String strOrNull = watch.getMacAddress().orNull();
                hnp.d("WearOsApiManager", "find device paired device :" + d7b.a(strOrNull) + ",register device:" + d7b.a(str));
                e eVar = new e(strOrNull, str, function1, watch);
                nodeStatusListener = eVar;
                lo4.devicePrimary.wearOsNodeApi.b(eVar);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(Optional activeWatchFace) {
        Intrinsics.checkNotNullParameter(activeWatchFace, "activeWatchFace");
        hnp.a("WearOsApiManager", "subscribeActiveChanged activeWatchFace " + activeWatchFace);
        for (a aVar : activeChangedListeners) {
            if (activeWatchFace.isPresent()) {
                Object obj = activeWatchFace.get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                aVar.a((FavoriteWatchFace) obj);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit x(List watchfaces) {
        Intrinsics.checkNotNullParameter(watchfaces, "watchfaces");
        hnp.a("WearOsApiManager", "subscribeAvailableChanged watchfaces " + watchfaces);
        Iterator<T> it = availableChangedListeners.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(watchfaces);
        }
        return Unit.INSTANCE;
    }

    public static final Unit z(WatchFaceEditingRequest request) {
        Object next;
        LiveWatchFaceEditor liveEditor;
        Intrinsics.checkNotNullParameter(request, "request");
        hnp.d("WearOsApiManager", "subscribeEditingRequests " + request);
        isEditingRequests = true;
        int i = d.$EnumSwitchMapping$0[request.getSessionTransferAction().ordinal()];
        if (i == 1 || i == 2) {
            List<? extends FavoriteWatchFace> list = latestFavoriteWatchFaces;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((FavoriteWatchFace) next).getFavoriteId() == request.getFavoriteId()) {
                        break;
                    }
                }
                final FavoriteWatchFace favoriteWatchFace = (FavoriteWatchFace) next;
                hnp.d("WearOsApiManager", "currentWatchFace " + favoriteWatchFace);
                if (favoriteWatchFace != null && (liveEditor = favoriteWatchFace.getLiveEditor()) != null) {
                    if (liveEditor.getEditingState().getCurrentValue() == LiveWatchFaceEditor.EditingState.CAN_EDIT) {
                        liveEditor.resumeEditing(request.getSessionToken(), 466, LiveWatchFaceEditor.PreviewCompressionType.WEBP_LOSSY, 75).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.f4p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return n4p.A((SuccessOrFailure) obj);
                            }
                        });
                    }
                    liveEditor.getPhotoSupportType().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.g4p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return n4p.B(favoriteWatchFace, (LiveWatchFaceEditor.PhotoSupportType) obj);
                        }
                    });
                }
            }
        } else if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public final StreamDisposable C(WatchFacesModel it) {
        return it.getFavoriteWatchFaces().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.k4p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4p.D((List) obj);
            }
        });
    }

    public final void E(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        n(mac, new Function1() { // from class: com.oplus.aiunit.vision.h4p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4p.F((WatchFacesModel) obj);
            }
        });
    }

    public final void addActiveChangedListener(@NotNull a onActiveListener) {
        Intrinsics.checkNotNullParameter(onActiveListener, "onActiveListener");
        activeChangedListeners.add(onActiveListener);
    }

    public final void addAvailableChangedListener(@NotNull b onAvailableListener) {
        Intrinsics.checkNotNullParameter(onAvailableListener, "onAvailableListener");
        availableChangedListeners.add(onAvailableListener);
    }

    public final void addFavoriteChangedListener(@NotNull c onFavoriteListener) {
        Intrinsics.checkNotNullParameter(onFavoriteListener, "onFavoriteListener");
        hnp.a("WearOsApiManager", "addFavoritesListener create  ThreadName :" + Thread.currentThread().getName() + " onFavoriteListener " + onFavoriteListener);
        favoriteChangedListeners.add(onFavoriteListener);
    }

    public final void j() {
        hnp.a("WearOsApiManager", "disposeAllSubscribes ");
        k(activeWatchFaceDispose);
        k(favoriteWatchFaceDispose);
        k(availableWatchFaceDispose);
        k(editingRequestsDispose);
    }

    public final void k(@Nullable StreamDisposable dispose) {
        if (dispose == null || dispose.isDisposed()) {
            return;
        }
        dispose.dispose();
    }

    @Nullable
    public final WatchFacesModel l() {
        return activeWatchFacesModel;
    }

    public final void m() {
        hnp.a("WearOsApiManager", "registerWatchFaceChangedListeners ");
        WatchFacesModel watchFacesModel = activeWatchFacesModel;
        if (watchFacesModel != null) {
            n4p n4pVar = a;
            activeWatchFaceDispose = n4pVar.u(watchFacesModel);
            favoriteWatchFaceDispose = n4pVar.C(watchFacesModel);
            availableWatchFaceDispose = n4pVar.w(watchFacesModel);
            editingRequestsDispose = n4pVar.y(watchFacesModel);
        }
    }

    public final void n(final String mac, final Function1<? super WatchFacesModel, Unit> callback) {
        hnp.d("WearOsApiManager", "watchFaceModelListener start register");
        CompanionSdk.INSTANCE.getApiProvider().getWatchApi().getPairedWatches().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.i4p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4p.o(mac, callback, (Result) obj);
            }
        });
    }

    public final void p() {
        activeWatchFacesModel = null;
        r();
        j();
    }

    public final void q() {
        favoriteChangedListeners.clear();
    }

    public final void r() {
        hnp.a("WearOsApiManager", "removeAllListeners ");
        t();
        s();
        q();
    }

    public final void removeActiveListener(@NotNull a onActiveListener) {
        Intrinsics.checkNotNullParameter(onActiveListener, "onActiveListener");
        activeChangedListeners.remove(onActiveListener);
    }

    public final void removeAvailableListener(@NotNull b onAvailableListener) {
        Intrinsics.checkNotNullParameter(onAvailableListener, "onAvailableListener");
        availableChangedListeners.remove(onAvailableListener);
    }

    public final void removeFavoriteListener(@NotNull c onFavoriteListener) {
        Intrinsics.checkNotNullParameter(onFavoriteListener, "onFavoriteListener");
        favoriteChangedListeners.remove(onFavoriteListener);
    }

    public final void s() {
        favoriteChangedListeners.clear();
    }

    public final void t() {
        favoriteChangedListeners.clear();
    }

    public final StreamDisposable u(WatchFacesModel it) {
        return it.getActiveWatchFace().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.j4p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4p.v((Optional) obj);
            }
        });
    }

    public final StreamDisposable w(WatchFacesModel it) {
        return it.getAvailableWatchFaces().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.l4p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4p.x((List) obj);
            }
        });
    }

    public final StreamDisposable y(WatchFacesModel it) {
        return it.getWatchFaceEditingRequests().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.m4p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n4p.z((WatchFaceEditingRequest) obj);
            }
        });
    }
}
