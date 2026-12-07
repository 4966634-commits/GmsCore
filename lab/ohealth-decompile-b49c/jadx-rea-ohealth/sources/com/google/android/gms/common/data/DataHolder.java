package com.google.android.gms.common.data;

import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ieq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.pd4;
import com.oplus.aiunit.vision.xoh;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@KeepName
/* loaded from: classes3.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable, AutoCloseable {

    @NonNull
    public static final Parcelable.Creator<DataHolder> CREATOR = new ieq();
    private static final a zak = new com.google.android.gms.common.data.a(new String[0], null);
    final int zaa;
    Bundle zab;
    int[] zac;
    int zad;
    boolean zae;
    private final String[] zaf;
    private final CursorWindow[] zag;
    private final int zah;

    @Nullable
    private final Bundle zai;
    private boolean zaj;

    public static class a {
        public final String[] a;
        public final ArrayList b = new ArrayList();
        public final HashMap c = new HashMap();

        public /* synthetic */ a(String[] strArr, String str, byte[] bArr) {
            this.a = (String[]) ise.l(strArr);
        }

        public final /* synthetic */ String[] a() {
            return this.a;
        }

        public final /* synthetic */ ArrayList b() {
            return this.b;
        }
    }

    public /* synthetic */ DataHolder(a aVar, int i, Bundle bundle, byte[] bArr) {
        this(aVar, i, (Bundle) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static a builder(@NonNull String[] strArr) {
        return new a(strArr, null, 0 == true ? 1 : 0);
    }

    @NonNull
    public static DataHolder empty(int i) {
        return new DataHolder(zak, i, (Bundle) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0181, code lost:
    
        if (r12 != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0183, code lost:
    
        r5 = new java.lang.StringBuilder(java.lang.String.valueOf(r11).length() + 63);
        r5.append("Couldn't populate window data for row ");
        r5.append(r11);
        r5.append(" - allocating new window.");
        android.util.Log.d("DataHolder", r5.toString());
        r9.freeLastRow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a7, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a8, code lost:
    
        r0 = new android.database.CursorWindow(false);
        r0.setStartPosition(r11);
        r0.setNumColumns(r21.a().length);
        r10.add(r0);
        r11 = r11 - 1;
        r9 = r0;
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01be, code lost:
    
        r11 = r11 + 1;
        r7 = r5;
        r0 = r18;
        r5 = r19;
        r6 = r20;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01c9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01cb, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01d3, code lost:
    
        throw new com.google.android.gms.common.data.zac("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01d4, code lost:
    
        r1 = r10.size();
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01db, code lost:
    
        ((android.database.CursorWindow) r10.get(r7)).close();
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01e7, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.database.CursorWindow] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static CursorWindow[] zae(a aVar, int i) {
        ?? r5;
        ArrayList arrayList;
        String str;
        String str2;
        String str3;
        String str4;
        boolean zPutDouble;
        String str5 = ")";
        String str6 = "Allocating additional cursor window for large data set (row ";
        boolean z = false;
        if (aVar.a().length == 0) {
            return new CursorWindow[0];
        }
        ArrayList arrayListB = aVar.b();
        int size = arrayListB.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(cursorWindow);
        cursorWindow.setNumColumns(aVar.a().length);
        int i2 = 0;
        boolean z2 = false;
        CursorWindow cursorWindow2 = cursorWindow;
        while (i2 < size) {
            try {
                boolean zAllocRow = cursorWindow2.allocRow();
                ?? r9 = cursorWindow2;
                if (!zAllocRow) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 61);
                    sb.append(str6);
                    sb.append(i2);
                    sb.append(str5);
                    Log.d("DataHolder", sb.toString());
                    CursorWindow cursorWindow3 = new CursorWindow(z);
                    cursorWindow3.setStartPosition(i2);
                    cursorWindow3.setNumColumns(aVar.a().length);
                    arrayList2.add(cursorWindow3);
                    boolean zAllocRow2 = cursorWindow3.allocRow();
                    r9 = cursorWindow3;
                    if (!zAllocRow2) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList2.remove(cursorWindow3);
                        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
                    }
                }
                Map map = (Map) arrayListB.get(i2);
                boolean zPutString = true;
                ?? r7 = z;
                while (true) {
                    try {
                        if (r7 >= aVar.a().length) {
                            arrayList = arrayListB;
                            str = str5;
                            str2 = str6;
                            if (zPutString) {
                                r5 = 0;
                                z2 = false;
                                CursorWindow cursorWindow4 = r9;
                            }
                        } else {
                            if (!zPutString) {
                                arrayList = arrayListB;
                                str = str5;
                                str2 = str6;
                                break;
                            }
                            String str7 = aVar.a()[r7];
                            ArrayList arrayList3 = arrayListB;
                            Object obj = map.get(str7);
                            if (obj == null) {
                                zPutString = r9.putNull(i2, r7);
                                str3 = str5;
                            } else {
                                str3 = str5;
                                if (obj instanceof String) {
                                    zPutString = r9.putString((String) obj, i2, r7);
                                } else {
                                    if (obj instanceof Long) {
                                        str4 = str6;
                                        zPutDouble = r9.putLong(((Long) obj).longValue(), i2, r7);
                                    } else {
                                        str4 = str6;
                                        if (obj instanceof Integer) {
                                            zPutDouble = r9.putLong(((Integer) obj).intValue(), i2, r7);
                                        } else if (obj instanceof Boolean) {
                                            zPutDouble = r9.putLong(true != ((Boolean) obj).booleanValue() ? 0L : 1L, i2, r7);
                                        } else if (obj instanceof byte[]) {
                                            zPutDouble = r9.putBlob((byte[]) obj, i2, r7);
                                        } else if (obj instanceof Double) {
                                            zPutDouble = r9.putDouble(((Double) obj).doubleValue(), i2, r7);
                                        } else {
                                            if (!(obj instanceof Float)) {
                                                String string = obj.toString();
                                                StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 32 + string.length());
                                                sb2.append("Unsupported object for column ");
                                                sb2.append(str7);
                                                sb2.append(": ");
                                                sb2.append(string);
                                                throw new IllegalArgumentException(sb2.toString());
                                            }
                                            zPutDouble = r9.putDouble(((Float) obj).floatValue(), i2, r7);
                                        }
                                    }
                                    zPutString = zPutDouble;
                                    arrayListB = arrayList3;
                                    str5 = str3;
                                    str6 = str4;
                                    r7++;
                                }
                            }
                            str4 = str6;
                            arrayListB = arrayList3;
                            str5 = str3;
                            str6 = str4;
                            r7++;
                        }
                    } catch (RuntimeException e) {
                        e = e;
                        r5 = 0;
                    }
                }
            } catch (RuntimeException e2) {
                e = e2;
                r5 = z;
            }
        }
        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
    }

    private final void zaf(String str, int i) {
        Bundle bundle = this.zab;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new IllegalArgumentException("No such column: ".concat(String.valueOf(str)));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i < 0 || i >= this.zad) {
            throw new CursorIndexOutOfBoundsException(i, this.zad);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.zae) {
                    this.zae = true;
                    int i = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.zag;
                        if (i >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i].close();
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            if (this.zaj && this.zag.length > 0 && !isClosed()) {
                close();
                String string = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(string);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    public boolean getBoolean(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getLong(i, this.zab.getInt(str)) == 1;
    }

    @NonNull
    public byte[] getByteArray(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getBlob(i, this.zab.getInt(str));
    }

    public int getCount() {
        return this.zad;
    }

    public int getInteger(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getInt(i, this.zab.getInt(str));
    }

    public long getLong(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getLong(i, this.zab.getInt(str));
    }

    @Nullable
    public Bundle getMetadata() {
        return this.zai;
    }

    public int getStatusCode() {
        return this.zah;
    }

    @NonNull
    public String getString(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getString(i, this.zab.getInt(str));
    }

    public int getWindowIndex(int i) {
        int length;
        int i2 = 0;
        ise.r(i >= 0 && i < this.zad);
        while (true) {
            int[] iArr = this.zac;
            length = iArr.length;
            if (i2 >= length) {
                break;
            }
            if (i < iArr[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == length ? i2 - 1 : i2;
    }

    public boolean hasColumn(@NonNull String str) {
        return this.zab.containsKey(str);
    }

    public boolean hasNull(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].isNull(i, this.zab.getInt(str));
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.zae;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        String[] strArr = this.zaf;
        int iA = xoh.a(parcel);
        xoh.I(parcel, 1, strArr, false);
        xoh.K(parcel, 2, this.zag, i, false);
        xoh.u(parcel, 3, getStatusCode());
        xoh.j(parcel, 4, getMetadata(), false);
        xoh.u(parcel, 1000, this.zaa);
        xoh.b(parcel, iA);
        if ((i & 1) != 0) {
            close();
        }
    }

    public final void zaa() {
        this.zab = new Bundle();
        int i = 0;
        while (true) {
            String[] strArr = this.zaf;
            if (i >= strArr.length) {
                break;
            }
            this.zab.putInt(strArr[i], i);
            i++;
        }
        CursorWindow[] cursorWindowArr = this.zag;
        this.zac = new int[cursorWindowArr.length];
        int numRows = 0;
        for (int i2 = 0; i2 < cursorWindowArr.length; i2++) {
            this.zac[i2] = numRows;
            numRows += cursorWindowArr[i2].getNumRows() - (numRows - cursorWindowArr[i2].getStartPosition());
        }
        this.zad = numRows;
    }

    public final float zab(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getFloat(i, this.zab.getInt(str));
    }

    public final double zac(@NonNull String str, int i, int i2) {
        zaf(str, i);
        return this.zag[i2].getDouble(i, this.zab.getInt(str));
    }

    public final void zad(@NonNull String str, int i, int i2, @NonNull CharArrayBuffer charArrayBuffer) {
        zaf(str, i);
        this.zag[i2].copyStringToBuffer(i, this.zab.getInt(str), charArrayBuffer);
    }

    public DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, @Nullable Bundle bundle) {
        this.zae = false;
        this.zaj = true;
        this.zaa = i;
        this.zaf = strArr;
        this.zag = cursorWindowArr;
        this.zah = i2;
        this.zai = bundle;
    }

    public DataHolder(@NonNull String[] strArr, @NonNull CursorWindow[] cursorWindowArr, int i, @Nullable Bundle bundle) {
        this.zae = false;
        this.zaj = true;
        this.zaa = 1;
        this.zaf = (String[]) ise.l(strArr);
        this.zag = (CursorWindow[]) ise.l(cursorWindowArr);
        this.zah = i;
        this.zai = bundle;
        zaa();
    }

    /* JADX WARN: Finally extract failed */
    public DataHolder(@NonNull Cursor cursor, int i, @Nullable Bundle bundle) {
        int startPosition;
        pd4 pd4Var = new pd4(cursor);
        String[] columnNames = pd4Var.getColumnNames();
        ArrayList arrayList = new ArrayList();
        try {
            int count = pd4Var.getCount();
            CursorWindow window = pd4Var.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                startPosition = 0;
            } else {
                window.acquireReference();
                pd4Var.h(null);
                arrayList.add(window);
                startPosition = window.getNumRows();
            }
            while (startPosition < count) {
                if (!pd4Var.moveToPosition(startPosition)) {
                    break;
                }
                CursorWindow window2 = pd4Var.getWindow();
                if (window2 != null) {
                    window2.acquireReference();
                    pd4Var.h(null);
                } else {
                    window2 = new CursorWindow(false);
                    window2.setStartPosition(startPosition);
                    pd4Var.fillWindow(startPosition, window2);
                }
                if (window2.getNumRows() == 0) {
                    break;
                }
                arrayList.add(window2);
                startPosition = window2.getStartPosition() + window2.getNumRows();
            }
            pd4Var.close();
            this(columnNames, (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]), i, bundle);
        } catch (Throwable th) {
            pd4Var.close();
            throw th;
        }
    }

    private DataHolder(a aVar, int i, @Nullable Bundle bundle) {
        this(aVar.a(), zae(aVar, -1), i, (Bundle) null);
    }

    public /* synthetic */ DataHolder(a aVar, int i, Bundle bundle, int i2, byte[] bArr) {
        this(aVar.a(), zae(aVar, -1), i, bundle);
    }
}
