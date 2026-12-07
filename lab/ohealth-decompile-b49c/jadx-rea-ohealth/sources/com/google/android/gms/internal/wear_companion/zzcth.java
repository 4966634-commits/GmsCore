package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.companion.AssociationInfo;
import android.companion.CompanionDeviceManager;
import android.companion.DeviceNotAssociatedException;
import android.content.Context;
import android.content.IntentSender;
import android.net.MacAddress;
import android.os.Build;
import android.util.Log;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import com.oplus.aiunit.vision.e3r;
import com.oplus.aiunit.vision.p2r;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@SuppressLint({"NewApi", "MissingPermission"})
/* loaded from: classes3.dex */
public final class zzcth implements CdmPermissionSyncApi {
    private static final zzctf zza = new zzctf(null);
    private static final String[] zze = zzbni.zza(zzctd.zza(), "[PermissionSyncApi]");
    private final Context zzb;

    @ChecksSdkIntAtLeast(api = 26)
    private final CompanionDeviceManager zzc;
    private final boolean zzd;

    public zzcth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
        Object systemService = context.getSystemService("companiondevice");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.companion.CompanionDeviceManager");
        this.zzc = (CompanionDeviceManager) systemService;
        this.zzd = Build.VERSION.SDK_INT >= 34;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi
    public final void attachSystemDataTransport(int i, InputStream inputStream, OutputStream outputStream) throws DeviceNotAssociatedException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        if (this.zzd) {
            this.zzc.attachSystemDataTransport(i, inputStream, outputStream);
            return;
        }
        String[] strArr = zze;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str : StringsKt.chunked("This functionality is not available under the current API level.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.w(strArr[0], sb.toString());
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi
    @ChecksSdkIntAtLeast(api = 34)
    public final IntentSender buildPermissionTransferUserConsentIntent(int i) {
        return this.zzc.buildPermissionTransferUserConsentIntent(i);
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi
    public final void detachSystemDataTransport(int i) throws DeviceNotAssociatedException {
        this.zzc.detachSystemDataTransport(i);
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi
    public final List<CdmPermissionSyncApi.CdmAssociationInfo> getAssociatedDeviceInfo() {
        if (Build.VERSION.SDK_INT < 33) {
            String[] strArr = zze;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("getAssociatedDeviceInfo is not available under the current API level.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            return CollectionsKt.emptyList();
        }
        List myAssociations = this.zzc.getMyAssociations();
        Intrinsics.checkNotNullExpressionValue(myAssociations, "getMyAssociations(...)");
        List list = myAssociations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssociationInfo associationInfoA = p2r.a(it.next());
            int id = associationInfoA.getId();
            MacAddress deviceMacAddress = associationInfoA.getDeviceMacAddress();
            CharSequence displayName = associationInfoA.getDisplayName();
            arrayList.add(new CdmPermissionSyncApi.CdmAssociationInfo(id, deviceMacAddress, displayName != null ? displayName.toString() : null));
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi
    public final boolean isApiAvailable() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi
    public final void startSystemDataTransfer(int i, CdmPermissionSyncApi.SystemDataTransferResultReceiver resultReceiver) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(resultReceiver, "resultReceiver");
        CompanionDeviceManager companionDeviceManager = this.zzc;
        Method method = companionDeviceManager.getClass().getMethod("startSystemDataTransfer", Integer.TYPE, Executor.class, e3r.a());
        Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
        method.invoke(companionDeviceManager, Integer.valueOf(i), this.zzb.getMainExecutor(), new zzctg(resultReceiver));
    }
}
