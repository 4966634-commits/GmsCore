package com.oplus.aiunit.vision;

import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class voc {
    public static MusicProto.BookFileInfo a(wmc wmcVar) {
        MusicProto.BookFileInfo.Builder builderNewBuilder = MusicProto.BookFileInfo.newBuilder();
        builderNewBuilder.setMusicName(wmcVar.i());
        builderNewBuilder.setMusicTitle(wmcVar.j());
        builderNewBuilder.setMusicArtist(zpl.c(wmcVar.c(), 63));
        return builderNewBuilder.build();
    }

    public static MusicProto.MusicFileInfo b(wmc wmcVar) {
        MusicProto.MusicFileInfo.Builder builderNewBuilder = MusicProto.MusicFileInfo.newBuilder();
        builderNewBuilder.setMusicName(wmcVar.i());
        builderNewBuilder.setMusicTitle(wmcVar.j());
        builderNewBuilder.setMusicArtist(zpl.c(wmcVar.c(), 63));
        builderNewBuilder.setMusicAlbum(zpl.c(wmcVar.a(), 99));
        return builderNewBuilder.build();
    }

    public static void c(wmc wmcVar) {
        f2b.c("MusicTransferSendPresenter", "deleteMusicInfo");
        MusicProto.DelMusicFiles.Builder builderNewBuilder = MusicProto.DelMusicFiles.newBuilder();
        builderNewBuilder.setPackTotal(1);
        builderNewBuilder.setDataIndex(1);
        builderNewBuilder.addMusicFiles(b(wmcVar));
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 12, builderNewBuilder.build().toByteArray()));
    }

    public static void d(List<wmc> list) {
        f2b.c("MusicTransferSendPresenter", "deleteMusicInfoList with size: " + list.size());
        int size = list.size();
        int i = size / 4;
        if (size % 4 != 0) {
            i++;
        }
        int i2 = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            MusicProto.DelMusicFiles.Builder builderNewBuilder = MusicProto.DelMusicFiles.newBuilder();
            builderNewBuilder.setPackTotal(i);
            builderNewBuilder.setDataIndex(i3);
            int i4 = 0;
            while (i4 < 4 && i2 < size) {
                builderNewBuilder.addMusicFiles(b(list.get(i2)));
                i4++;
                i2++;
            }
            lo4.devicePrimary.messageApi.b(new MessageEvent(8, 12, builderNewBuilder.build().toByteArray()));
        }
    }

    public static void e(int i) {
        f2b.c("MusicTransferSendPresenter", "requestPushMusicFileList with musicSize: " + i);
        MusicProto.MusicSyncHeapInfo.Builder builderNewBuilder = MusicProto.MusicSyncHeapInfo.newBuilder();
        builderNewBuilder.setFileTotal(i);
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 10, builderNewBuilder.build().toByteArray()));
    }

    public static void f() {
        f2b.c("MusicTransferSendPresenter", "requestSyncMusicInfoList");
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 13, null));
    }

    public static void g() {
        f2b.c("MusicTransferSendPresenter", "requestSyncPlaylistInfo");
        lo4.devicePrimary.messageApi.b(new MessageEvent(8, 15, null));
    }

    public static void h(List<wmc> list) {
        f2b.c("MusicTransferSendPresenter", "syncMusicInfoList with size: " + list.size());
        int size = list.size();
        int i = size / 4;
        if (size % 4 != 0) {
            i++;
        }
        int i2 = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            MusicProto.SyncMusicFiles.Builder builderNewBuilder = MusicProto.SyncMusicFiles.newBuilder();
            builderNewBuilder.setPackTotal(i);
            builderNewBuilder.setDataIndex(i3);
            int i4 = 0;
            while (i4 < 4 && i2 < size) {
                builderNewBuilder.addMusicFiles(b(list.get(i2)));
                i4++;
                i2++;
            }
            lo4.devicePrimary.messageApi.b(new MessageEvent(8, 11, builderNewBuilder.build().toByteArray()));
        }
    }

    public static void i(Map<String, List<wmc>> map) {
        f2b.c("MusicTransferSendPresenter", "syncPlaylistInfo");
        Set<Map.Entry<String, List<wmc>>> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            MusicProto.ReqSyncMusicBook.Builder builderNewBuilder = MusicProto.ReqSyncMusicBook.newBuilder();
            builderNewBuilder.setPackTotal(1);
            builderNewBuilder.setDataIndex(1);
            lo4.devicePrimary.messageApi.b(new MessageEvent(8, 14, builderNewBuilder.build().toByteArray()));
            return;
        }
        Iterator<Map.Entry<String, List<wmc>>> it = setEntrySet.iterator();
        int i = 0;
        while (it.hasNext()) {
            int size = it.next().getValue().size();
            i += size / 18;
            if (size % 18 != 0) {
                i++;
            }
            if (size == 0) {
                i++;
            }
        }
        int i2 = 1;
        for (Map.Entry<String, List<wmc>> entry : setEntrySet) {
            int size2 = entry.getValue().size();
            int i3 = size2 / 18;
            if (size2 % 18 != 0) {
                i3++;
            }
            if (size2 == 0) {
                i3++;
            }
            int i4 = 1;
            int i5 = 0;
            while (i4 <= i3) {
                MusicProto.ReqSyncMusicBook.Builder builderNewBuilder2 = MusicProto.ReqSyncMusicBook.newBuilder();
                builderNewBuilder2.setPackTotal(i);
                builderNewBuilder2.setDataIndex(i2);
                MusicProto.MusicBookInfo.Builder builderNewBuilder3 = MusicProto.MusicBookInfo.newBuilder();
                builderNewBuilder3.setMusicBookName(entry.getKey());
                int i6 = 0;
                while (i6 < 18 && i5 < size2) {
                    builderNewBuilder3.addBookFile(a(entry.getValue().get(i5)));
                    i6++;
                    i5++;
                }
                builderNewBuilder2.addMusicBook(builderNewBuilder3.build());
                lo4.devicePrimary.messageApi.b(new MessageEvent(8, 14, builderNewBuilder2.build().toByteArray()));
                i4++;
                i2++;
            }
        }
    }
}
