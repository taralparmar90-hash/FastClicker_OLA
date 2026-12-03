package x;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class kj extends li {
    public final TextView h;
    public final ej i;
    public boolean j;

    public kj(TextView textView) {
        super(18);
        this.h = textView;
        this.j = true;
        this.i = new ej(textView);
    }

    @Override // x.li
    public final InputFilter[] j(InputFilter[] inputFilterArr) {
        if (!this.j) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof ej) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            ej ejVar = this.i;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = ejVar;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == ejVar) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // x.li
    public final boolean o() {
        return this.j;
    }

    @Override // x.li
    public final void t(boolean z) {
        if (z) {
            TextView textView = this.h;
            textView.setTransformationMethod(z(textView.getTransformationMethod()));
        }
    }

    @Override // x.li
    public final void w(boolean z) {
        this.j = z;
        TextView textView = this.h;
        textView.setTransformationMethod(z(textView.getTransformationMethod()));
        textView.setFilters(j(textView.getFilters()));
    }

    @Override // x.li
    public final TransformationMethod z(TransformationMethod transformationMethod) {
        if (this.j) {
            return ((transformationMethod instanceof nj) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new nj(transformationMethod);
        }
        return transformationMethod instanceof nj ? ((nj) transformationMethod).a : transformationMethod;
    }
}
