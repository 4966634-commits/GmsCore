package com.google.android.gms.internal.wear_companion;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.CustomValueStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.DoubleRangeStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.LongRangeStyleOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzidq implements zzidl {
    public static final zzidp zza = new zzidp(null);
    private final Resources zzb;

    public zzidq(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.zzb = resources;
    }

    private final List zzb(List list) {
        List<zzazd> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzazd zzazdVar : list2) {
            byte[] bArrZzs = zzazdVar.zza().zza().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
            String strZzc = zzazdVar.zzc().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
            String strZzc2 = zzazdVar.zze() ? zzazdVar.zzg().zzc() : zzazdVar.zzc().zzc();
            Intrinsics.checkNotNull(strZzc2);
            byte[] bArrZzs2 = zzazdVar.zzb().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs2, "toByteArray(...)");
            Drawable drawableZzi = zzi(bArrZzs2);
            List listZzd = zzazdVar.zzd();
            Intrinsics.checkNotNullExpressionValue(listZzd, "getChildSettingIndexList(...)");
            arrayList.add(new zziey(bArrZzs, strZzc, strZzc2, drawableZzi, listZzd));
        }
        return arrayList;
    }

    private final List zzc(List list) {
        List<zzaxo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzaxo zzaxoVar : list2) {
            byte[] bArrZzs = zzaxoVar.zza().zza().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
            String strZzc = zzaxoVar.zzc().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
            String strZzc2 = zzaxoVar.zzd() ? zzaxoVar.zze().zzc() : zzaxoVar.zzc().zzc();
            Intrinsics.checkNotNull(strZzc2);
            List listZzb = zzaxoVar.zzb();
            Intrinsics.checkNotNullExpressionValue(listZzb, "getColorsList(...)");
            arrayList.add(new zziey(bArrZzs, strZzc, strZzc2, zzj(listZzb), CollectionsKt.emptyList()));
        }
        return arrayList;
    }

    private final List zzd(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new LongRangeStyleOption(((zzazj) it.next()).zza().zzc()));
        }
        return arrayList;
    }

    private final List zze(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new DoubleRangeStyleOption(((zzayu) it.next()).zza().zzc()));
        }
        return arrayList;
    }

    private final List zzf(List list) {
        List<zzayi> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzayi zzayiVar : list2) {
            List listZzb = zzayiVar.zzb();
            Intrinsics.checkNotNullExpressionValue(listZzb, "getComplicationOverlaysList(...)");
            List<zzaxy> list3 = listZzb;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (zzaxy zzaxyVar : list3) {
                arrayList2.add(new zzifc(zzaxyVar.zza().zzc(), zzaxyVar.zzb().zzc()));
            }
            byte[] bArrZzs = zzayiVar.zza().zza().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
            String strZzc = zzayiVar.zzc().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
            String strZzc2 = zzayiVar.zze() ? zzayiVar.zzg().zzc() : zzayiVar.zzc().zzc();
            Intrinsics.checkNotNull(strZzc2);
            byte[] bArrZzs2 = zzayiVar.zzd().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs2, "toByteArray(...)");
            arrayList.add(new zzieu(bArrZzs, strZzc, strZzc2, zzi(bArrZzs2), arrayList2));
        }
        return arrayList;
    }

    private final List zzg(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            byte[] bArrZzs = ((zzayo) it.next()).zza().zza().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
            arrayList.add(new CustomValueStyleOption(bArrZzs));
        }
        return arrayList;
    }

    private final List zzh(List list) {
        List<zzaxi> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzaxi zzaxiVar : list2) {
            byte[] bArrZzs = zzaxiVar.zza().zza().zzs();
            Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
            arrayList.add(new zzies(bArrZzs, zzaxiVar.zzb().zzc()));
        }
        return arrayList;
    }

    private final Drawable zzi(byte[] bArr) {
        return new BitmapDrawable(this.zzb, BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
    }

    private final Drawable zzj(List list) {
        zzbnk zzbnkVarZza = zzbnj.zza("getDrawableFromColorList");
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            if (list.size() > 0) {
                Path path = new Path();
                path.addCircle(50.0f, 50.0f, Math.min(100, 100) / 2.0f, Path.Direction.CCW);
                canvas.clipPath(path);
                canvas.drawColor(((Number) CollectionsKt.first(list)).intValue());
                if (list.size() > 1) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(-45.0f, 50.0f, 50.0f);
                    int size = list.size();
                    for (int i = 1; i < size; i++) {
                        Path path2 = new Path();
                        path2.addRect(0.0f, (i * 100) / list.size(), 100.0f, 100.0f, Path.Direction.CW);
                        path2.transform(matrix);
                        canvas.clipPath(path2);
                        canvas.drawColor(((Number) list.get(i)).intValue(), PorterDuff.Mode.SRC);
                    }
                }
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.zzb, bitmapCreateBitmap);
            zzbnkVarZza.zza();
            return bitmapDrawable;
        } catch (Throwable th) {
            zzbnkVarZza.zza();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzidl
    public final List zza(zzbaf styleSchema) {
        Intrinsics.checkNotNullParameter(styleSchema, "styleSchema");
        zzbnk zzbnkVarZza = zzbnj.zza("UserStyleSchemaParserImpl.parse");
        try {
            List<zzbaj> listZza = styleSchema.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getUserStyleCategoriesOrBuilderList(...)");
            ArrayList arrayList = new ArrayList();
            for (zzbaj zzbajVar : listZza) {
                if (zzbajVar.zzg()) {
                    zzaxl zzaxlVarZzh = zzbajVar.zzh();
                    Intrinsics.checkNotNullExpressionValue(zzaxlVarZzh, "getBooleanUserStyleSetting(...)");
                    List listZzb = zzaxlVarZzh.zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb, "getOptionsList(...)");
                    List listZzh = zzh(listZzb);
                    int iZzc = zzaxlVarZzh.zza().zze().zzc();
                    String strZzc = zzaxlVarZzh.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
                    String strZzc2 = zzaxlVarZzh.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc2, "getValue(...)");
                    String strZzc3 = zzaxlVarZzh.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc3, "getValue(...)");
                    byte[] bArrZzs = zzaxlVarZzh.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
                    Drawable drawableZzi = zzi(bArrZzs);
                    List listZzb2 = zzbajVar.zzh().zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb2, "getOptionsList(...)");
                    arrayList.add(new zziet(strZzc, strZzc2, strZzc3, drawableZzi, zzh(listZzb2), (BooleanStyleOption) listZzh.get(iZzc)));
                } else if (zzbajVar.zza()) {
                    zzazm zzazmVarZzb = zzbajVar.zzb();
                    Intrinsics.checkNotNullExpressionValue(zzazmVarZzb, "getLongRangeUserStyleSetting(...)");
                    List listZzb3 = zzazmVarZzb.zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb3, "getOptionsList(...)");
                    List listZzd = zzd(listZzb3);
                    int iZzc2 = zzazmVarZzb.zza().zze().zzc();
                    String strZzc4 = zzazmVarZzb.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc4, "getValue(...)");
                    String strZzc5 = zzazmVarZzb.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc5, "getValue(...)");
                    String strZzc6 = zzazmVarZzb.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc6, "getValue(...)");
                    byte[] bArrZzs2 = zzazmVarZzb.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs2, "toByteArray(...)");
                    arrayList.add(new zzifa(strZzc4, strZzc5, strZzc6, zzi(bArrZzs2), zzazmVarZzb.zzc().zzc(), zzazmVarZzb.zzd().zzc(), zzazmVarZzb.zze().zzc(), listZzd, (LongRangeStyleOption) listZzd.get(iZzc2)));
                } else if (zzbajVar.zzc()) {
                    zzayx zzayxVarZzd = zzbajVar.zzd();
                    Intrinsics.checkNotNullExpressionValue(zzayxVarZzd, "getDoubleRangeUserStyleSetting(...)");
                    List listZzb4 = zzayxVarZzd.zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb4, "getOptionsList(...)");
                    List listZze = zze(listZzb4);
                    int iZzc3 = zzayxVarZzd.zza().zze().zzc();
                    String strZzc7 = zzayxVarZzd.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc7, "getValue(...)");
                    String strZzc8 = zzayxVarZzd.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc8, "getValue(...)");
                    String strZzc9 = zzayxVarZzd.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc9, "getValue(...)");
                    byte[] bArrZzs3 = zzayxVarZzd.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs3, "toByteArray(...)");
                    arrayList.add(new zziex(strZzc7, strZzc8, strZzc9, zzi(bArrZzs3), zzayxVarZzd.zzc().zzc(), zzayxVarZzd.zzd().zzc(), zzayxVarZzd.zze().zzc(), listZze, (DoubleRangeStyleOption) listZze.get(iZzc3)));
                } else if (zzbajVar.zze()) {
                    zzazg zzazgVarZzf = zzbajVar.zzf();
                    Intrinsics.checkNotNullExpressionValue(zzazgVarZzf, "getListUserStyleSetting(...)");
                    String strZzc10 = zzazgVarZzf.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc10, "getValue(...)");
                    String strZzc11 = zzazgVarZzf.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc11, "getValue(...)");
                    String strZzc12 = zzazgVarZzf.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc12, "getValue(...)");
                    byte[] bArrZzs4 = zzazgVarZzf.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs4, "toByteArray(...)");
                    Drawable drawableZzi2 = zzi(bArrZzs4);
                    List listZzb5 = zzbajVar.zzf().zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb5, "getOptionsList(...)");
                    List listZzb6 = zzb(listZzb5);
                    byte[] bArrZzs5 = zzazgVarZzf.zzc().zza().zza().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs5, "toByteArray(...)");
                    String strZzc13 = zzazgVarZzf.zzc().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc13, "getValue(...)");
                    String strZzc14 = zzazgVarZzf.zzc().zze() ? zzazgVarZzf.zzc().zzg().zzc() : zzazgVarZzf.zzc().zzc().zzc();
                    Intrinsics.checkNotNull(strZzc14);
                    byte[] bArrZzs6 = zzazgVarZzf.zzc().zzb().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs6, "toByteArray(...)");
                    Drawable drawableZzi3 = zzi(bArrZzs6);
                    List listZzd2 = zzazgVarZzf.zzc().zzd();
                    Intrinsics.checkNotNullExpressionValue(listZzd2, "getChildSettingIndexList(...)");
                    arrayList.add(new zziez(strZzc10, strZzc11, strZzc12, drawableZzi2, listZzb6, new zziey(bArrZzs5, strZzc13, strZzc14, drawableZzi3, listZzd2)));
                } else if (zzbajVar.zzm()) {
                    zzaxr zzaxrVarZzn = zzbajVar.zzn();
                    Intrinsics.checkNotNullExpressionValue(zzaxrVarZzn, "getColorUserStyleSetting(...)");
                    String strZzc15 = zzaxrVarZzn.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc15, "getValue(...)");
                    String strZzc16 = zzaxrVarZzn.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc16, "getValue(...)");
                    String strZzc17 = zzaxrVarZzn.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc17, "getValue(...)");
                    byte[] bArrZzs7 = zzaxrVarZzn.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs7, "toByteArray(...)");
                    Drawable drawableZzi4 = zzi(bArrZzs7);
                    List listZzb7 = zzbajVar.zzn().zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb7, "getOptionsList(...)");
                    List listZzc = zzc(listZzb7);
                    byte[] bArrZzs8 = zzaxrVarZzn.zzc().zza().zza().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs8, "toByteArray(...)");
                    String strZzc18 = zzaxrVarZzn.zzc().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc18, "getValue(...)");
                    String strZzc19 = zzaxrVarZzn.zzc().zzd() ? zzaxrVarZzn.zzc().zze().zzc() : zzaxrVarZzn.zzc().zzc().zzc();
                    Intrinsics.checkNotNull(strZzc19);
                    List listZzb8 = zzaxrVarZzn.zzc().zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb8, "getColorsList(...)");
                    arrayList.add(new zziez(strZzc15, strZzc16, strZzc17, drawableZzi4, listZzc, new zziey(bArrZzs8, strZzc18, strZzc19, zzj(listZzb8), CollectionsKt.emptyList())));
                } else if (zzbajVar.zzi()) {
                    zzayl zzaylVarZzj = zzbajVar.zzj();
                    Intrinsics.checkNotNullExpressionValue(zzaylVarZzj, "getComplicationsUserStyleSetting(...)");
                    List listZzb9 = zzaylVarZzj.zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb9, "getOptionsList(...)");
                    List listZzf = zzf(listZzb9);
                    int iZzc4 = zzaylVarZzj.zza().zze().zzc();
                    String strZzc20 = zzaylVarZzj.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc20, "getValue(...)");
                    String strZzc21 = zzaylVarZzj.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc21, "getValue(...)");
                    String strZzc22 = zzaylVarZzj.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc22, "getValue(...)");
                    byte[] bArrZzs9 = zzaylVarZzj.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs9, "toByteArray(...)");
                    arrayList.add(new zziev(strZzc20, strZzc21, strZzc22, zzi(bArrZzs9), listZzf, (zzieu) listZzf.get(iZzc4)));
                } else if (zzbajVar.zzk()) {
                    zzayr zzayrVarZzl = zzbajVar.zzl();
                    Intrinsics.checkNotNullExpressionValue(zzayrVarZzl, "getCustomValueUserStyleSetting(...)");
                    List listZzb10 = zzayrVarZzl.zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb10, "getOptionsList(...)");
                    List listZzg = zzg(listZzb10);
                    int iZzc5 = zzayrVarZzl.zza().zze().zzc();
                    String strZzc23 = zzayrVarZzl.zza().zza().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc23, "getValue(...)");
                    String strZzc24 = zzayrVarZzl.zza().zzb().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc24, "getValue(...)");
                    String strZzc25 = zzayrVarZzl.zza().zzc().zzc();
                    Intrinsics.checkNotNullExpressionValue(strZzc25, "getValue(...)");
                    byte[] bArrZzs10 = zzayrVarZzl.zza().zzd().zzs();
                    Intrinsics.checkNotNullExpressionValue(bArrZzs10, "toByteArray(...)");
                    Drawable drawableZzi5 = zzi(bArrZzs10);
                    List listZzb11 = zzayrVarZzl.zzb();
                    Intrinsics.checkNotNullExpressionValue(listZzb11, "getOptionsList(...)");
                    arrayList.add(new zziew(strZzc23, strZzc24, strZzc25, drawableZzi5, zzg(listZzb11), (CustomValueStyleOption) listZzg.get(iZzc5)));
                }
            }
            zzbnkVarZza.zza();
            return arrayList;
        } catch (Throwable th) {
            zzbnkVarZza.zza();
            throw th;
        }
    }
}
