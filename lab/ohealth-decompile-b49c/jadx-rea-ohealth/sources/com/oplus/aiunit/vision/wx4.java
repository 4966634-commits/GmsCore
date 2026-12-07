package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.util.SparseArray;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.option.DataInsertOption;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public class wx4 {
    public static boolean a = false;

    public static void a(List<DataInsertOption> list, SportHealthData sportHealthData, int i) {
        OneTimeSport oneTimeSport = (OneTimeSport) sportHealthData;
        km8.e("DataDivideUtil", String.format("divideInsertTrack addInsertData is dividing:%s, sportMode:%s, startTime:%s, endTime:%s", Boolean.valueOf(oneTimeSport.getBoolean("is_dividing")), Integer.valueOf(oneTimeSport.getSportMode()), Long.valueOf(sportHealthData.getStartTimestamp()), Long.valueOf(sportHealthData.getEndTimestamp())));
        ArrayList arrayList = new ArrayList();
        arrayList.add(((OneTimeSport) sportHealthData).copyData());
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(arrayList);
        dataInsertOption.setDataTable(i);
        list.add(dataInsertOption);
    }

    public static void b(List<DataInsertOption> list, List<SportHealthData> list2, int i) {
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(list2);
        dataInsertOption.setDataTable(i);
        list.add(dataInsertOption);
    }

    public static void c(SparseArray<List<SportHealthData>> sparseArray, List<SportHealthData> list, int i) {
        List<SportHealthData> list2 = sparseArray.get(i);
        ArrayList arrayList = new ArrayList(list);
        if (list2 != null) {
            list2.addAll(arrayList);
            sparseArray.append(i, list2);
        } else {
            sparseArray.append(i, arrayList);
        }
        list.clear();
    }

    public static void d(int i, List<?> list, IDataReadResultListener iDataReadResultListener) throws RemoteException {
        if (iDataReadResultListener == null) {
            km8.i("DataDivideUtil", "divideBigDataList listener is  null, table is " + i);
            return;
        }
        if (l80.b(list)) {
            km8.i("DataDivideUtil", "divideList list is null or empty, table is " + i);
            iDataReadResultListener.onResult(null, i, 1);
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            km8.e("DataDivideUtil", "divideBigDataList index is " + i2 + ", table is " + i);
            int i3 = i2 + 50;
            if (i3 >= size) {
                if (a) {
                    iDataReadResultListener.onResult(hz4.n(list.subList(i2, size), i), i, 1);
                } else {
                    iDataReadResultListener.onResult(list.subList(i2, size), i, 1);
                }
            } else if (a) {
                iDataReadResultListener.onResult(hz4.n(list.subList(i2, i3), i), i, 0);
            } else {
                iDataReadResultListener.onResult(list.subList(i2, i3), i, 0);
            }
            i2 = i3;
        }
    }

    public static void e(int i, List<?> list, IDataReadResultListener iDataReadResultListener) throws RemoteException {
        if (iDataReadResultListener == null) {
            km8.i("DataDivideUtil", "divideHRNewCardList listener is  null, table is " + i);
            return;
        }
        if (l80.b(list)) {
            km8.i("DataDivideUtil", "divideList list is null or empty, table is " + i);
            iDataReadResultListener.onResult(null, i, 1);
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            km8.e("DataDivideUtil", "divideHRNewCardList index is " + i2 + ", table is " + i);
            int i3 = i2 + 2;
            if (i3 >= size) {
                iDataReadResultListener.onResult(list.subList(i2, size), i, 1);
            } else {
                iDataReadResultListener.onResult(list.subList(i2, i3), i, 0);
            }
            i2 = i3;
        }
    }

    public static void f(int i, List<HealthOriginData> list, IDataReadResultListener iDataReadResultListener) throws RemoteException {
        if (iDataReadResultListener == null) {
            km8.i("DataDivideUtil", "divideHealthOriginList listener is  null, table is " + i);
            return;
        }
        if (l80.b(list)) {
            km8.i("DataDivideUtil", "divideList list is null or empty, table is " + i);
            iDataReadResultListener.onResult(null, i, 1);
            return;
        }
        for (HealthOriginData healthOriginData : list) {
            String data = healthOriginData.getData();
            if (data != null && data.length() > 0) {
                try {
                    healthOriginData.setData(x1q.c(data));
                } catch (Exception e) {
                    km8.i("DataDivideUtil", "divideHealthOriginList uncompress e = " + e.getMessage() + ", type = " + healthOriginData.getDataType());
                }
            }
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            km8.e("DataDivideUtil", "divideHealthOriginList index is " + i2 + ", table is " + i);
            int i3 = i2 + 2;
            if (i3 >= size) {
                iDataReadResultListener.onResult(list.subList(i2, size), i, 1);
            } else {
                iDataReadResultListener.onResult(list.subList(i2, i3), i, 0);
            }
            i2 = i3;
        }
    }

    public static void g(List<SportHealthData> list, List<DataInsertOption> list2, int i) {
        String strA = "";
        for (SportHealthData sportHealthData : list) {
            try {
                km8.e("DataDivideUtil", String.format("divideInsertHealthOriginData health original length:%s", Integer.valueOf(((HealthOriginData) sportHealthData).getData().length())));
                strA = x1q.a(((HealthOriginData) sportHealthData).getData());
                ((HealthOriginData) sportHealthData).setData(strA);
            } catch (IOException e) {
                km8.b("DataDivideUtil", "divideInsertHealthOriginData e = " + e.getMessage());
            }
            km8.e("DataDivideUtil", String.format("divideInsertHealthOriginData compress length:%s", Integer.valueOf(strA.length())));
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 2;
            if (i3 >= size) {
                b(list2, list.subList(i2, size), i);
            } else {
                b(list2, list.subList(i2, i3), i);
            }
            i2 = i3;
        }
    }

    public static List<DataInsertOption> h(DataInsertOption dataInsertOption) {
        List<SportHealthData> datas = dataInsertOption.getDatas();
        ArrayList arrayList = new ArrayList();
        int dataTable = dataInsertOption.getDataTable();
        if (l80.b(datas)) {
            arrayList.add(dataInsertOption);
            return arrayList;
        }
        SportHealthData sportHealthData = datas.get(0);
        if (sportHealthData instanceof OneTimeSport) {
            if (l80.a(((OneTimeSport) sportHealthData).getData())) {
                i(datas, arrayList, dataTable);
                return arrayList;
            }
            j(datas, arrayList, dataTable);
            return arrayList;
        }
        if (dataTable == 1016) {
            g(datas, arrayList, dataTable);
            return arrayList;
        }
        i(datas, arrayList, dataTable);
        return arrayList;
    }

    public static void i(List<SportHealthData> list, List<DataInsertOption> list2, int i) {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 300;
            if (i3 >= size) {
                b(list2, list.subList(i2, size), i);
            } else {
                b(list2, list.subList(i2, i3), i);
            }
            i2 = i3;
        }
    }

    public static void j(List<SportHealthData> list, List<DataInsertOption> list2, int i) {
        String strA = "";
        for (SportHealthData sportHealthData : list) {
            try {
                km8.e("DataDivideUtil", String.format("divideInsertTrack track original length:%s", Integer.valueOf(((OneTimeSport) sportHealthData).getData().length())));
                strA = x1q.a(((OneTimeSport) sportHealthData).getData());
            } catch (IOException e) {
                km8.b("DataDivideUtil", "divideInsertTrack e = " + e.getMessage());
            }
            int length = strA.length();
            km8.e("DataDivideUtil", String.format("divideInsertTrack compress length:%s", Integer.valueOf(length)));
            OneTimeSport oneTimeSport = (OneTimeSport) sportHealthData;
            oneTimeSport.putBoolean("track_is_zip", true);
            if (length == 0) {
                a(list2, sportHealthData, i);
            } else {
                int i2 = 0;
                while (i2 < length) {
                    int i3 = 262144 + i2;
                    if (i3 >= length) {
                        oneTimeSport.setData(strA.substring(i2, length));
                        oneTimeSport.putBoolean("is_dividing", false);
                    } else {
                        oneTimeSport.setData(strA.substring(i2, i3));
                        oneTimeSport.putBoolean("is_dividing", true);
                    }
                    a(list2, sportHealthData, i);
                    km8.e("DataDivideUtil", String.format("divideInsertTrack index:%s", Integer.valueOf(i3)));
                    i2 = i3;
                }
            }
        }
    }

    public static void k(int i, List<?> list, IDataReadResultListener iDataReadResultListener) throws RemoteException {
        if (iDataReadResultListener == null) {
            km8.i("DataDivideUtil", "divideList listener is  null, table is " + i);
            return;
        }
        if (l80.b(list)) {
            km8.i("DataDivideUtil", "divideList list is null or empty, table is " + i);
            iDataReadResultListener.onResult(null, i, 1);
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            km8.e("DataDivideUtil", "divideList index is " + i2 + ", table is " + i);
            int i3 = i2 + 300;
            if (i3 >= size) {
                if (a) {
                    iDataReadResultListener.onResult(hz4.n(list.subList(i2, size), i), i, 1);
                } else {
                    iDataReadResultListener.onResult(list.subList(i2, size), i, 1);
                }
            } else if (a) {
                iDataReadResultListener.onResult(hz4.n(list.subList(i2, i3), i), i, 0);
            } else {
                iDataReadResultListener.onResult(list.subList(i2, i3), i, 0);
            }
            i2 = i3;
        }
    }

    public static void l(int i, List<?> list, IDataReadResultListener iDataReadResultListener) throws RemoteException {
        if (iDataReadResultListener == null) {
            km8.i("DataDivideUtil", "divideTrackData listener is  null, table is " + i);
            return;
        }
        if (l80.b(list)) {
            km8.i("DataDivideUtil", "divideTrackData list is null or empty");
            iDataReadResultListener.onResult(null, i, 1);
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            OneTimeSport oneTimeSport = (OneTimeSport) list.get(i2);
            if (oneTimeSport == null) {
                km8.i("DataDivideUtil", "divideTrackData data is null");
            } else {
                String data = oneTimeSport.getData();
                km8.a("DataDivideUtil", String.format("divideTrackData compress data:%s", data));
                if (l80.a(data)) {
                    k(i, Collections.singletonList(oneTimeSport), iDataReadResultListener);
                } else {
                    int length = data.length();
                    km8.e("DataDivideUtil", String.format("divideTrackData compress length:%s", Integer.valueOf(data.length())));
                    if (length == 0) {
                        iDataReadResultListener.onResult(null, i, 1);
                    } else {
                        int i3 = 0;
                        while (i3 < length) {
                            km8.e("DataDivideUtil", "divideTrackData index is " + i3);
                            int i4 = 262144 + i3;
                            if (i4 >= length) {
                                oneTimeSport.setData(data.substring(i3, length));
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(oneTimeSport);
                                iDataReadResultListener.onResult(arrayList, i, 1);
                            } else {
                                oneTimeSport.setData(data.substring(i3, i4));
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(oneTimeSport);
                                iDataReadResultListener.onResult(arrayList2, i, 0);
                            }
                            i3 = i4;
                        }
                    }
                }
            }
        }
    }

    public static boolean m(List<SportHealthData> list, int i, int i2, List<SportHealthData> list2, SparseArray<List<SportHealthData>> sparseArray) {
        if (i != 1004) {
            return n(list, i, i2, list2, sparseArray);
        }
        o(list, i, i2, list2, sparseArray);
        return false;
    }

    public static boolean n(List<SportHealthData> list, int i, int i2, List<SportHealthData> list2, SparseArray<List<SportHealthData>> sparseArray) {
        if (!l80.b(list)) {
            list2.addAll(list);
        }
        if (i2 != 1) {
            return i2 == 2;
        }
        if (l80.b(list2)) {
            km8.i("DataDivideUtil", "packageDivideData() partData is null");
            return false;
        }
        c(sparseArray, list2, i);
        return false;
    }

    public static void o(List<SportHealthData> list, int i, int i2, List<SportHealthData> list2, SparseArray<List<SportHealthData>> sparseArray) {
        OneTimeSport oneTimeSport;
        String strC;
        if (l80.b(list2)) {
            oneTimeSport = null;
            strC = null;
        } else {
            oneTimeSport = (OneTimeSport) list2.get(0);
            strC = oneTimeSport.getData();
        }
        if (!l80.b(list)) {
            if (oneTimeSport == null) {
                oneTimeSport = (OneTimeSport) list.get(0);
                list2.add(oneTimeSport);
            } else {
                strC = strC + ((OneTimeSport) list.get(0)).getData();
                oneTimeSport.setData(strC);
            }
        }
        if (oneTimeSport == null) {
            km8.i("DataDivideUtil", "packageTrackDivide data is null");
            return;
        }
        if (i2 != 1 || l80.b(list2)) {
            return;
        }
        try {
            strC = x1q.c(oneTimeSport.getData());
        } catch (Exception unused) {
            km8.b("DataDivideUtil", "packageDivideTrackData zip exception, track_data = " + strC);
        }
        oneTimeSport.setData(strC);
        list2.set(0, oneTimeSport);
        c(sparseArray, list2, i);
    }

    public static void p(boolean z) {
        a = z;
    }
}
