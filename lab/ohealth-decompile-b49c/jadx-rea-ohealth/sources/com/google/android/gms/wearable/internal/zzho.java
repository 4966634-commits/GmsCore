package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemAsset;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.rv4;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzho extends rv4 implements DataItem {
    private final int zza;

    public zzho(DataHolder dataHolder, int i, int i2) {
        super(dataHolder, i);
        this.zza = i2;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final /* synthetic */ Object freeze() {
        return new zzhl(this);
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Map<String, DataItemAsset> getAssets() {
        int i = this.zza;
        HashMap map = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            zzhk zzhkVar = new zzhk(this.mDataHolder, this.mDataRow + i2);
            if (zzhkVar.getString("asset_key") != null) {
                map.put(zzhkVar.getString("asset_key"), zzhkVar);
            }
        }
        return map;
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final byte[] getData() {
        return getByteArray("data");
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final Uri getUri() {
        return Uri.parse(getString("path"));
    }

    @Override // com.google.android.gms.wearable.DataItem
    public final DataItem setData(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        boolean zIsLoggable = Log.isLoggable("DataItem", 3);
        byte[] byteArray = getByteArray("data");
        Map<String, DataItemAsset> assets = getAssets();
        StringBuilder sb = new StringBuilder("DataItemRef{ ");
        sb.append("uri=".concat(String.valueOf(getUri())));
        sb.append(", dataSz=".concat((byteArray == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(byteArray.length)).toString()));
        int size = assets.size();
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 12);
        sb2.append(", numAssets=");
        sb2.append(size);
        sb.append(sb2.toString());
        if (zIsLoggable && !assets.isEmpty()) {
            sb.append(", assets=[");
            String str = "";
            for (Map.Entry<String, DataItemAsset> entry : assets.entrySet()) {
                String key = entry.getKey();
                String id = entry.getValue().getId();
                StringBuilder sb3 = new StringBuilder(str.length() + String.valueOf(key).length() + 2 + String.valueOf(id).length());
                sb3.append(str);
                sb3.append(key);
                sb3.append(": ");
                sb3.append(id);
                sb.append(sb3.toString());
                str = Consistents.SPLIT_DOS;
            }
            sb.append("]");
        }
        sb.append(" }");
        return sb.toString();
    }
}
