package com.fastclicker;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public interface IFastInput extends IInterface {
    public static final String DESCRIPTOR = "com.fastclicker.IFastInput";

    public static class Default implements IFastInput {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.fastclicker.IFastInput
        public void destroy() {
        }

        @Override // com.fastclicker.IFastInput
        public boolean ping() {
            return false;
        }

        @Override // com.fastclicker.IFastInput
        public boolean swipe(int i, int i2, int i3, int i4, int i5) {
            return false;
        }

        @Override // com.fastclicker.IFastInput
        public boolean tap(int i, int i2) {
            return false;
        }

        @Override // com.fastclicker.IFastInput
        public boolean tapDirect(int i, int i2) {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements IFastInput {
        static final int TRANSACTION_destroy = 16777115;
        static final int TRANSACTION_ping = 4;
        static final int TRANSACTION_swipe = 3;
        static final int TRANSACTION_tap = 2;
        static final int TRANSACTION_tapDirect = 5;

        public static class Proxy implements IFastInput {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.fastclicker.IFastInput
            public void destroy() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFastInput.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_destroy, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IFastInput.DESCRIPTOR;
            }

            @Override // com.fastclicker.IFastInput
            public boolean ping() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFastInput.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.fastclicker.IFastInput
            public boolean swipe(int i, int i2, int i3, int i4, int i5) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFastInput.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.fastclicker.IFastInput
            public boolean tap(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFastInput.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.fastclicker.IFastInput
            public boolean tapDirect(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFastInput.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IFastInput.DESCRIPTOR);
        }

        public static IFastInput asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IFastInput.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFastInput)) ? new Proxy(iBinder) : (IFastInput) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            int iTap;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IFastInput.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IFastInput.DESCRIPTOR);
                return true;
            }
            if (i == 2) {
                iTap = tap(parcel.readInt(), parcel.readInt());
            } else if (i == 3) {
                iTap = swipe(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            } else {
                if (i != 4) {
                    if (i == 5) {
                        iTap = tapDirect(parcel.readInt(), parcel.readInt());
                    } else {
                        if (i != TRANSACTION_destroy) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        destroy();
                        parcel2.writeNoException();
                    }
                    return true;
                }
                iTap = ping();
            }
            parcel2.writeNoException();
            parcel2.writeInt(iTap);
            return true;
        }
    }

    void destroy();

    boolean ping();

    boolean swipe(int i, int i2, int i3, int i4, int i5);

    boolean tap(int i, int i2);

    boolean tapDirect(int i, int i2);
}
