package s_a.s_a.s_a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes6.dex */
public interface s_b extends IInterface {

    public static abstract class s_a extends Binder implements s_b {

        /* renamed from: s_a.s_a.s_a.s_b$s_a$s_a, reason: collision with other inner class name */
        public static class C0653s_a implements s_b {

            /* renamed from: s_a, reason: collision with root package name */
            public IBinder f155s_a;

            public C0653s_a(IBinder iBinder) {
                this.f155s_a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f155s_a;
            }

            @Override // s_a.s_a.s_a.s_b
            public String s_b(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.oplus.stdid.IStdID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f155s_a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static s_b s_a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof s_b)) ? new C0653s_a(iBinder) : (s_b) iInterfaceQueryLocalInterface;
        }
    }

    String s_b(String str, String str2, String str3);
}
