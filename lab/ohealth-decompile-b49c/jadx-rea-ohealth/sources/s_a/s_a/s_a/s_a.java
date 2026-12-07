package s_a.s_a.s_a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.aiunit.vision.abq;

/* loaded from: classes6.dex */
public interface s_a extends IInterface {

    /* renamed from: s_a.s_a.s_a.s_a$s_a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0651s_a extends Binder implements s_a {

        /* renamed from: s_a, reason: collision with root package name */
        public static final String f153s_a = abq.d("Y29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA==");

        /* renamed from: s_a.s_a.s_a.s_a$s_a$s_a, reason: collision with other inner class name */
        public static class C0652s_a implements s_a {

            /* renamed from: s_a, reason: collision with root package name */
            public IBinder f154s_a;

            public C0652s_a(IBinder iBinder) {
                this.f154s_a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f154s_a;
            }

            @Override // s_a.s_a.s_a.s_a
            public String s_a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0651s_a.f153s_a);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.f154s_a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static s_a s_a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f153s_a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof s_a)) ? new C0652s_a(iBinder) : (s_a) iInterfaceQueryLocalInterface;
        }
    }

    String s_a(String str, String str2, String str3);
}
