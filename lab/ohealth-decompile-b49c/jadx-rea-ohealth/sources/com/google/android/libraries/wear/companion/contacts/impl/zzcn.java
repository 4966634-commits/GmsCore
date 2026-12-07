package com.google.android.libraries.wear.companion.contacts.impl;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcxz;
import com.google.android.libraries.wear.companion.R;
import com.google.common.collect.ImmutableSet;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.v1o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzcn implements zzcxz {
    public static final zzcm zza = new zzcm(null);
    private static final ImmutableSet zze;
    private static final String zzf;
    private final Context zzb;
    private final PackageManager zzc;
    private final AccountManager zzd;

    static {
        ImmutableSet immutableSetOf = ImmutableSet.of("android.provider.ALTERNATE_CONTACTS_STRUCTURE", "android.provider.CONTACTS_STRUCTURE");
        Intrinsics.checkNotNullExpressionValue(immutableSetOf, "of(...)");
        zze = immutableSetOf;
        String strZzb = zzbne.zzb("ContactsXmlParser");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzcn(Context context, PackageManager packageManager, AccountManager accountManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(accountManager, "accountManager");
        this.zzb = context;
        this.zzc = packageManager;
        this.zzd = accountManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List zza() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ArrayIteratorKt.iterator(this.zzd.getAuthenticatorTypes());
        while (it.hasNext()) {
            Intent intent = new Intent("android.content.SyncAdapter").setPackage(((AuthenticatorDescription) it.next()).packageName);
            Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
            PackageManager packageManager = this.zzc;
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "queryIntentServices(...)");
            Iterator<ResolveInfo> it2 = listQueryIntentServices.iterator();
            while (it2.hasNext()) {
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null) {
                    v1o it3 = zze.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        String str = (String) it3.next();
                        XmlResourceParser xmlResourceParserLoadXmlMetaData = serviceInfo.loadXmlMetaData(packageManager, str);
                        if (xmlResourceParserLoadXmlMetaData != null) {
                            String str2 = zzf;
                            if (Log.isLoggable(str2, 4)) {
                                String str3 = serviceInfo.name;
                                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 24 + String.valueOf(str).length());
                                sb.append("Metadata loaded from: ");
                                sb.append(str3);
                                sb.append(Consistents.SPLIT_DOS);
                                sb.append(str);
                                Iterator<String> it4 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                                while (it4.hasNext()) {
                                    Log.i(str2, it4.next());
                                }
                            }
                            arrayList.add(xmlResourceParserLoadXmlMetaData);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxz
    public final Set zzb() {
        List<XmlResourceParser> listZza = zza();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (XmlResourceParser xmlResourceParser : listZza) {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
            int next = xmlResourceParser.next();
            while (true) {
                if (next == 2) {
                    String name = xmlResourceParser.getName();
                    if ("ContactsAccountType".equals(name) || "ContactsSource".equals(name)) {
                        int depth = xmlResourceParser.getDepth();
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            if (next2 == 2) {
                                if (xmlResourceParser.getDepth() == depth + 1 && "ContactsDataKind".equals(xmlResourceParser.getName())) {
                                    TypedArray typedArrayObtainStyledAttributes = this.zzb.obtainStyledAttributes(attributeSetAsAttributeSet, R.styleable.ContactsDataKind);
                                    Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                                    String string = typedArrayObtainStyledAttributes.getString(R.styleable.ContactsDataKind_android_mimeType);
                                    if (string != null) {
                                        linkedHashSet.add(string);
                                    }
                                }
                            } else if (next2 != 3 || xmlResourceParser.getDepth() > depth) {
                            }
                        }
                    } else {
                        String str = zzf;
                        if (Log.isLoggable(str, 5)) {
                            Iterator<String> it = StringsKt.chunked("Top level element must be ContactsAccountType not ".concat(String.valueOf(name)), 4064 - str.length()).iterator();
                            while (it.hasNext()) {
                                Log.w(str, it.next());
                            }
                        }
                    }
                } else if (next != 1) {
                    next = xmlResourceParser.next();
                } else {
                    String str2 = zzf;
                    if (Log.isLoggable(str2, 5)) {
                        Iterator<String> it2 = StringsKt.chunked("No start tag found", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str2, it2.next());
                        }
                    }
                }
            }
        }
        return linkedHashSet;
    }
}
