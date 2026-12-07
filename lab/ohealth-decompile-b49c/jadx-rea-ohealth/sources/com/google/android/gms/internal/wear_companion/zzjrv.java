package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjrv {
    public static List zza(Map map, int i) {
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE];
        double dIntValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        for (Map.Entry entry : map.entrySet()) {
            zzjrg zzjrgVarZzb = zzjrg.zzb(((Integer) entry.getKey()).intValue());
            arrayList.add(zzjrgVarZzb);
            int iFloor = (int) Math.floor(zzjrgVarZzb.zzc());
            iArr[iFloor] = iArr[iFloor] + ((Integer) entry.getValue()).intValue();
            dIntValue += ((Integer) entry.getValue()).intValue();
        }
        double[] dArr = new double[LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE];
        for (int i2 = 0; i2 < 360; i2++) {
            double d = iArr[i2] / dIntValue;
            for (int i3 = i2 - 14; i3 < i2 + 16; i3++) {
                int iZzd = zzjsa.zzd(i3);
                dArr[iZzd] = dArr[iZzd] + d;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            zzjrg zzjrgVar = (zzjrg) arrayList.get(i4);
            double d2 = dArr[zzjsa.zzd((int) Math.round(zzjrgVar.zzc()))];
            if (zzjrgVar.zzd() >= 5.0d && d2 > 0.01d) {
                arrayList2.add(new zzjru(zzjrgVar, (d2 * 100.0d * 0.7d) + ((zzjrgVar.zzd() - 48.0d) * (zzjrgVar.zzd() < 48.0d ? 0.1d : 0.3d))));
            }
        }
        Collections.sort(arrayList2, new zzjrt());
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 90; i5 >= 15; i5--) {
            arrayList3.clear();
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                zzjrg zzjrgVar2 = ((zzjru) arrayList2.get(i6)).zza;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size3) {
                        arrayList3.add(zzjrgVar2);
                        break;
                    }
                    zzjrg zzjrgVar3 = (zzjrg) arrayList3.get(i7);
                    i7++;
                    if (180.0d - Math.abs(Math.abs(zzjrgVar2.zzc() - zzjrgVar3.zzc()) - 180.0d) < i5) {
                        break;
                    }
                }
                i6++;
                if (arrayList3.size() > 0) {
                    break;
                }
            }
            if (arrayList3.size() > 0) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (arrayList3.isEmpty()) {
            arrayList4.add(-12417548);
        }
        int size4 = arrayList3.size();
        for (int i8 = 0; i8 < size4; i8++) {
            arrayList4.add(Integer.valueOf(((zzjrg) arrayList3.get(i8)).zzf()));
        }
        return arrayList4;
    }
}
