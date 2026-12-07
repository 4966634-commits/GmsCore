package com.oplus.aiunit.vision;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.text.TextUtils;
import androidx.media3.common.C;
import com.google.protobuf.ByteString;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes2.dex */
public class d0i {
    public static final Map<String, List<byte[]>> a = new HashMap();

    public static void a(MusicProto.PlayInfo.Builder builder, String str) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        String currentConnectId;
        if (str == null || str.isEmpty() || (currentConnectId = lo4.managerApi.getCurrentConnectId()) == null || currentConnectId.isEmpty() || !((Boolean) ur5.d(currentConnectId).a(new z5o())).booleanValue()) {
            return;
        }
        List<byte[]> listH = h(str);
        if (listH.isEmpty()) {
            return;
        }
        Iterator<byte[]> it = listH.iterator();
        while (it.hasNext()) {
            builder.addSignatures(ByteString.copyFrom(it.next()));
        }
    }

    public static MusicProto.PlayInfo b(MediaMetadata mediaMetadata, PlaybackState playbackState, String str, String str2) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        f2b.o("music_control", "SendInfoPresenter createPlayInfo metadata = " + mediaMetadata + ", appName: " + str2);
        MusicProto.PlayInfo.Builder builderNewBuilder = MusicProto.PlayInfo.newBuilder();
        if (mediaMetadata != null) {
            String string = mediaMetadata.getString("android.media.metadata.TITLE");
            if (TextUtils.isEmpty(string)) {
                string = mediaMetadata.getString("android.media.metadata.DISPLAY_TITLE");
            }
            builderNewBuilder.setMusicTitle(string == null ? "" : zpl.a(string, 349));
            String string2 = mediaMetadata.getString("android.media.metadata.ARTIST");
            builderNewBuilder.setMusicArtist(string2 == null ? "" : zpl.a(string2, 63));
            String string3 = mediaMetadata.getString("android.media.metadata.ALBUM");
            builderNewBuilder.setMusicAlbum(string3 == null ? "" : zpl.a(string3, 99));
        }
        if (playbackState != null) {
            boolean z = (playbackState.getActions() & 512) != 0;
            boolean z2 = (playbackState.getActions() & 16) != 0;
            boolean z3 = (playbackState.getActions() & 32) != 0;
            f2b.c("music_control", "supportPlayPause: " + z + ", supportPrevious: " + z2 + ", supportNext: " + z3);
            builderNewBuilder.setSupportPlayPause(z);
            builderNewBuilder.setSupportPrevious(z2);
            builderNewBuilder.setSupportNext(z3);
        }
        builderNewBuilder.setMusicPackageName(str == null ? "" : zpl.a(str, 59));
        builderNewBuilder.setMusicAppName(str2 != null ? zpl.a(str2, 59) : "");
        a(builderNewBuilder, str);
        return builderNewBuilder.build();
    }

    public static MusicProto.PlayState.Builder c(int i) {
        MusicProto.PlayState.Builder builderNewBuilder = MusicProto.PlayState.newBuilder();
        if (i == 3) {
            builderNewBuilder.setPlayStateTypeValue(0);
            return builderNewBuilder;
        }
        builderNewBuilder.setPlayStateTypeValue(1);
        return builderNewBuilder;
    }

    public static MusicProto.ResponseForRequestTotalInfo.Builder d(boolean z, MusicProto.TotalInfo totalInfo, boolean z2) {
        MusicProto.ResponseForRequestTotalInfo.Builder builderNewBuilder = MusicProto.ResponseForRequestTotalInfo.newBuilder();
        builderNewBuilder.setIsPlaying(z);
        builderNewBuilder.setTotalInfo(totalInfo);
        builderNewBuilder.setHasPermission(z2);
        return builderNewBuilder;
    }

    public static MusicProto.VolumeInfo.Builder e(int i, int i2) {
        MusicProto.VolumeInfo.Builder builderNewBuilder = MusicProto.VolumeInfo.newBuilder();
        builderNewBuilder.setCurrentVolume(i);
        builderNewBuilder.setMaxVolume(i2);
        return builderNewBuilder;
    }

    public static boolean f(String str) {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId == null || currentConnectId.isEmpty()) {
            return true;
        }
        if (c27.c(str)) {
            return !((Boolean) ur5.d(currentConnectId).a(new z5o())).booleanValue();
        }
        return false;
    }

    public static int g(PlaybackState playbackState) {
        if (playbackState != null) {
            f2b.o("music_control", "SendInfoPresenter playState: " + playbackState.getState());
        } else {
            f2b.o("music_control", "SendInfoPresenter playState is null!");
        }
        if (playbackState != null) {
            return playbackState.getState();
        }
        return 2;
    }

    public static List<byte[]> h(String str) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        Map<String, List<byte[]>> map = a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        ArrayList arrayList = new ArrayList();
        try {
            Signature[] apkContentsSigners = new Signature[0];
            PackageInfo packageInfo = jf8.a().getPackageManager().getPackageInfo(str, C.BUFFER_FLAG_FIRST_SAMPLE);
            if (packageInfo != null) {
                SigningInfo signingInfo = packageInfo.signingInfo;
                apkContentsSigners = signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
            }
            for (Signature signature : apkContentsSigners) {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                messageDigest.update(signature.toByteArray());
                arrayList.add(messageDigest.digest());
            }
            a.put(str, arrayList);
            return arrayList;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException e) {
            f2b.g("music_control", "getSignatures error: " + e.getMessage());
            return arrayList;
        }
    }

    public static void i(boolean z, PlaybackState playbackState, MediaMetadata mediaMetadata, String str, String str2, int i, int i2, boolean z2) {
        f2b.o("music_control", "SendInfoPresenter reposeRequestTotalInfo");
        MusicProto.TotalInfo.Builder builderNewBuilder = MusicProto.TotalInfo.newBuilder();
        if (f(str)) {
            builderNewBuilder.setPlayState(c(2));
            builderNewBuilder.setPlayInfo(b(null, null, null, null));
            z = false;
        } else {
            builderNewBuilder.setPlayState(c(g(playbackState)));
            builderNewBuilder.setPlayInfo(b(mediaMetadata, playbackState, str, str2));
        }
        builderNewBuilder.setVolumeInfo(e(i, i2));
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 9, d(z, builderNewBuilder.build(), z2).build().toByteArray()));
    }

    public static void j() {
        f2b.o("music_control", "SendInfoPresenter sendMusicCloseInfo");
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 6, MusicProto.MusicCloseAction.newBuilder().build().toByteArray()));
    }

    public static void k(PlaybackState playbackState, MediaMetadata mediaMetadata, String str, String str2, int i, int i2) {
        if (f(str)) {
            return;
        }
        f2b.o("music_control", "SendInfoPresenter sendPlayInfo: " + g(playbackState));
        MusicProto.TotalInfo.Builder builderNewBuilder = MusicProto.TotalInfo.newBuilder();
        builderNewBuilder.setPlayState(c(g(playbackState)));
        builderNewBuilder.setPlayInfo(b(mediaMetadata, playbackState, str, str2));
        builderNewBuilder.setVolumeInfo(e(i, i2));
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 2, builderNewBuilder.build().toByteArray()));
    }

    public static void l(PlaybackState playbackState, MediaMetadata mediaMetadata, String str, String str2, int i, int i2) {
        if (f(str)) {
            return;
        }
        f2b.o("music_control", "SendInfoPresenter sendPlayStateInfo: " + g(playbackState));
        MusicProto.TotalInfo.Builder builderNewBuilder = MusicProto.TotalInfo.newBuilder();
        builderNewBuilder.setPlayState(c(g(playbackState)));
        builderNewBuilder.setPlayInfo(b(mediaMetadata, playbackState, str, str2));
        builderNewBuilder.setVolumeInfo(e(i, i2));
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 3, builderNewBuilder.build().toByteArray()));
    }

    public static void m(PlaybackState playbackState, MediaMetadata mediaMetadata, String str, String str2, int i, int i2) {
        if (playbackState == null && mediaMetadata == null) {
            f2b.o("music_control", "SendInfoPresenter sendTotalInfo ignore for no play! ");
            return;
        }
        if (f(str)) {
            return;
        }
        f2b.o("music_control", "SendInfoPresenter sendTotalInfo");
        MusicProto.TotalInfo.Builder builderNewBuilder = MusicProto.TotalInfo.newBuilder();
        builderNewBuilder.setPlayState(c(g(playbackState)));
        builderNewBuilder.setPlayInfo(b(mediaMetadata, playbackState, str, str2));
        builderNewBuilder.setVolumeInfo(e(i, i2));
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 7, builderNewBuilder.build().toByteArray()));
    }

    public static void n(int i, int i2) {
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 4, e(i, i2).build().toByteArray()));
    }
}
