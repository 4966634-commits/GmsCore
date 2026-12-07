package com.heytap.health.video.depth.overlay;

import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import com.oplus.aiunit.vision.ozd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u001d\u0010\u001a\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\"J\u001f\u0010&\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)J%\u0010,\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020.2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020.2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u0004\u0018\u00010\u00152\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0004078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020;078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109R\u0016\u0010?\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010@¨\u0006B"}, d2 = {"Lcom/heytap/health/video/depth/overlay/DepthOverlayExoPlaybackCoordinator;", "", "<init>", "()V", "", "j", "()Z", "Landroid/widget/FrameLayout;", "betweenHost", "topHost", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;)V", "o", "q", "d", "t", "v", "u", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;)Z", "", "Landroidx/media3/common/Player;", "players", "w", "(Ljava/util/List;)V", "x", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "player", "k", "(Landroidx/media3/common/Player;)V", CmcdData.STREAMING_FORMAT_SS, "host", TtmlNode.TAG_P, "(Landroid/widget/FrameLayout;)V", "r", "n", "independent", "y", "(Landroid/widget/FrameLayout;Z)V", "e", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;)Ljava/util/List;", "", "out", "f", "(Landroid/widget/FrameLayout;Ljava/util/List;)V", "", "g", "(Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;)I", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/widget/FrameLayout;)I", "Landroid/view/View;", "child", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;)Landroidx/media3/common/Player;", "Ljava/util/IdentityHashMap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/IdentityHashMap;", "playWhenReadyRestore", "Landroidx/media3/common/Player$Listener;", "b", "syncListeners", "Z", "groupSyncActive", "Ljava/util/List;", "groupPlayers", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthOverlayExoPlaybackCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthOverlayExoPlaybackCoordinator.kt\ncom/heytap/health/video/depth/overlay/DepthOverlayExoPlaybackCoordinator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,258:1\n1869#2,2:259\n1869#2,2:261\n1761#2,3:263\n1761#2,3:269\n1563#2:272\n1634#2,3:273\n1869#2,2:276\n1#3:266\n216#4,2:267\n*S KotlinDebug\n*F\n+ 1 DepthOverlayExoPlaybackCoordinator.kt\ncom/heytap/health/video/depth/overlay/DepthOverlayExoPlaybackCoordinator\n*L\n69#1:259,2\n100#1:261,2\n103#1:263,3\n161#1:269,3\n169#1:272\n169#1:273,3\n182#1:276,2\n149#1:267,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthOverlayExoPlaybackCoordinator {

    /* renamed from: c, reason: from kotlin metadata */
    public boolean groupSyncActive;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IdentityHashMap<Player, Boolean> playWhenReadyRestore = new IdentityHashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final IdentityHashMap<Player, Player.Listener> syncListeners = new IdentityHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<? extends Player> groupPlayers = CollectionsKt.emptyList();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OverlayGroupEndAction.values().length];
            try {
                iArr[OverlayGroupEndAction.RESTART_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OverlayGroupEndAction.HOLD_ENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void c(List<? extends Player> players) {
        for (final Player player : players) {
            if (!this.syncListeners.containsKey(player)) {
                Player.Listener listener = new Player.Listener() { // from class: com.heytap.health.video.depth.overlay.DepthOverlayExoPlaybackCoordinator$attachGroupSyncListeners$listener$1
                    @Override // androidx.media3.common.Player.Listener
                    public void onPlaybackStateChanged(int state) {
                        if (this.i.groupSyncActive && state == 4) {
                            this.i.k(player);
                        }
                    }
                };
                player.addListener(listener);
                this.syncListeners.put(player, listener);
            }
        }
    }

    public final void d() {
        i();
        this.groupSyncActive = false;
        this.groupPlayers = CollectionsKt.emptyList();
        this.playWhenReadyRestore.clear();
    }

    public final List<Player> e(FrameLayout betweenHost, FrameLayout topHost) {
        ArrayList arrayList = new ArrayList();
        f(betweenHost, arrayList);
        f(topHost, arrayList);
        return arrayList;
    }

    public final void f(FrameLayout host, List<Player> out) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            Player playerL = l(childAt);
            if (playerL != null) {
                out.add(playerL);
            }
        }
    }

    public final int g(FrameLayout betweenHost, FrameLayout topHost) {
        return h(betweenHost) + h(topHost);
    }

    public final int h(FrameLayout host) {
        int childCount = host.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            if (host.getChildAt(i2) instanceof ExoOverlayVideoView) {
                i++;
            }
        }
        return i;
    }

    public final void i() {
        for (Map.Entry<Player, Player.Listener> entry : this.syncListeners.entrySet()) {
            entry.getKey().removeListener(entry.getValue());
        }
        this.syncListeners.clear();
    }

    /* renamed from: j, reason: from getter */
    public final boolean getGroupSyncActive() {
        return this.groupSyncActive;
    }

    public final void k(Player player) {
        boolean z;
        if (this.groupSyncActive) {
            List<? extends Player> list = this.groupPlayers;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
            } else {
                for (Player player2 : list) {
                    if (player2 != player && player2.getPlayWhenReady() && player2.getPlaybackState() != 4 && player2.getPlaybackState() != 1) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            ozd ozdVar = ozd.a;
            long duration = player.getDuration();
            List<? extends Player> list2 = this.groupPlayers;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Player) it.next()).getDuration()));
            }
            int i = a.$EnumSwitchMapping$0[ozdVar.d(duration, arrayList, z).ordinal()];
            if (i == 1) {
                s();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                player.setPlayWhenReady(false);
                player.pause();
            }
        }
    }

    public final Player l(View child) {
        ExoOverlayVideoView exoOverlayVideoView = child instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) child : null;
        if (exoOverlayVideoView != null) {
            return exoOverlayVideoView.getPreviewPlayer();
        }
        return null;
    }

    public final void m(@NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost) {
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        n(betweenHost);
        n(topHost);
    }

    public final void n(FrameLayout host) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            Player playerL = l(childAt);
            if (playerL != null && !this.playWhenReadyRestore.containsKey(playerL)) {
                this.playWhenReadyRestore.put(playerL, Boolean.valueOf(playerL.getPlayWhenReady()));
                playerL.setPlayWhenReady(false);
                playerL.pause();
            }
        }
    }

    public final void o(@NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost) {
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        i();
        this.groupSyncActive = false;
        this.groupPlayers = CollectionsKt.emptyList();
        this.playWhenReadyRestore.clear();
        p(betweenHost);
        p(topHost);
    }

    public final void p(FrameLayout host) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
            if (exoOverlayVideoView != null) {
                exoOverlayVideoView.x();
            }
        }
    }

    public final void q(@NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost) {
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        r(betweenHost);
        r(topHost);
    }

    public final void r(FrameLayout host) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
            if (exoOverlayVideoView != null) {
                exoOverlayVideoView.y();
            }
        }
    }

    public final void s() {
        for (Player player : this.groupPlayers) {
            player.seekTo(0L);
            player.setPlayWhenReady(true);
            player.play();
        }
    }

    public final void t() {
        List<Pair> list = MapsKt.toList(this.playWhenReadyRestore);
        this.playWhenReadyRestore.clear();
        for (Pair pair : list) {
            Player player = (Player) pair.component1();
            Boolean bool = (Boolean) pair.component2();
            Intrinsics.checkNotNull(bool);
            player.setPlayWhenReady(bool.booleanValue());
            if (bool.booleanValue()) {
                player.play();
            }
        }
    }

    public final boolean u(FrameLayout betweenHost, FrameLayout topHost) {
        return g(betweenHost, topHost) >= 2;
    }

    public final void v(@NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost) {
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        if (u(betweenHost, topHost)) {
            w(e(betweenHost, topHost));
            return;
        }
        i();
        this.groupSyncActive = false;
        this.groupPlayers = CollectionsKt.emptyList();
        x(betweenHost, topHost);
    }

    public final void w(List<? extends Player> players) {
        boolean z;
        long currentPosition;
        this.groupSyncActive = true;
        this.groupPlayers = players;
        List<? extends Player> list = players;
        Iterator<T> it = list.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            } else {
                ((Player) it.next()).setRepeatMode(0);
            }
        }
        c(players);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((Player) it2.next()).getPlayWhenReady()) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z) {
            Iterator<T> it3 = list.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            currentPosition = ((Player) it3.next()).getCurrentPosition();
            while (it3.hasNext()) {
                long currentPosition2 = ((Player) it3.next()).getCurrentPosition();
                if (currentPosition < currentPosition2) {
                    currentPosition = currentPosition2;
                }
            }
        } else {
            currentPosition = 0;
        }
        for (Player player : players) {
            if (player.getPlaybackState() != 1 && !player.getPlayWhenReady() && (player.getPlaybackState() != 4 || !z)) {
                long duration = player.getDuration();
                player.seekTo(duration > 0 ? RangesKt.coerceAtLeast(RangesKt.coerceAtMost(currentPosition, duration - 1), 0L) : RangesKt.coerceAtLeast(currentPosition, 0L));
                player.setPlayWhenReady(true);
                player.play();
            }
        }
    }

    public final void x(FrameLayout betweenHost, FrameLayout topHost) {
        y(betweenHost, true);
        y(topHost, true);
    }

    public final void y(FrameLayout host, boolean independent) {
        int playbackState;
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            Player playerL = l(childAt);
            if (playerL != null) {
                if (independent) {
                    playerL.setRepeatMode(0);
                }
                if (!playerL.getPlayWhenReady() && (playbackState = playerL.getPlaybackState()) != 1) {
                    if (playbackState == 4) {
                        playerL.seekTo(0L);
                    }
                    playerL.setPlayWhenReady(true);
                    playerL.play();
                }
            }
        }
    }
}
