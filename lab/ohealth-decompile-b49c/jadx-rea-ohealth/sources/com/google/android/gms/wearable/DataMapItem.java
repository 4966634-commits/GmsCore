package com.google.android.gms.wearable;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.wearable_oem.zzce;
import com.google.android.gms.internal.wearable_oem.zzdd;
import com.oplus.aiunit.vision.xn0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class DataMapItem {
    private final Uri zza;
    private final DataMap zzb;

    private DataMapItem(DataItem dataItem) {
        DataMap dataMapZzb;
        this.zza = dataItem.getUri();
        DataItem dataItem2 = (DataItem) dataItem.freeze();
        byte[] data = dataItem2.getData();
        if (data == null && !dataItem2.getAssets().isEmpty()) {
            throw new IllegalArgumentException("Cannot create DataMapItem from a DataItem  that wasn't made with DataMapItem.");
        }
        if (data == null) {
            dataMapZzb = new DataMap();
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                int size = dataItem2.getAssets().size();
                for (int i = 0; i < size; i++) {
                    DataItemAsset dataItemAsset = dataItem2.getAssets().get(Integer.toString(i));
                    if (dataItemAsset == null) {
                        String string = dataItem2.toString();
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 53 + string.length());
                        sb.append("Cannot find DataItemAsset referenced in data at ");
                        sb.append(i);
                        sb.append(" for ");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    arrayList.add(Asset.createFromRef(dataItemAsset.getId()));
                }
                dataMapZzb = com.google.android.gms.internal.wearable_oem.zzt.zzb(new com.google.android.gms.internal.wearable_oem.zzs(com.google.android.gms.internal.wearable_oem.zzad.zzc(data, zzce.zza()), arrayList));
            } catch (zzdd | NullPointerException e) {
                String strValueOf = String.valueOf(dataItem2.getUri());
                String strEncodeToString = Base64.encodeToString(data, 0);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(strEncodeToString).length());
                sb2.append("Unable to parse datamap from dataItem. uri=");
                sb2.append(strValueOf);
                sb2.append(", data=");
                sb2.append(strEncodeToString);
                Log.w("DataItem", sb2.toString());
                throw new IllegalStateException("Unable to parse datamap from dataItem.  uri=".concat(String.valueOf(dataItem2.getUri())), e);
            }
        }
        this.zzb = dataMapZzb;
    }

    @NonNull
    public static DataMapItem fromDataItem(@NonNull DataItem dataItem) {
        xn0.d(dataItem, "dataItem must not be null");
        return new DataMapItem(dataItem);
    }

    @NonNull
    public DataMap getDataMap() {
        return this.zzb;
    }

    @NonNull
    public Uri getUri() {
        return this.zza;
    }
}
