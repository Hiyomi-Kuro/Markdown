package f;

/** Recovered from smali class f/e$e.smali; descriptor Lf/e$e;. */
public final class e$e extends c {
    final e a;
    final String b;
    final g.a c;

    e$e(e owner, String key, g.a contract) {
        this.a = owner;
        this.b = key;
        this.c = contract;
    }

    @Override
    public void b(Object input, q3.c options) {
        try {
        Object requestCode = e.b(this.a).get(this.b);
        g.a contract = this.c;
        if (requestCode == null) {
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + contract + " and input " + input + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        int value = ((Number) requestCode).intValue();
        e.c(this.a).add(this.b);
        try {
            this.a.i(value, this.c, input, options);
        } catch (Exception failure) {
            e.c(this.a).remove(this.b);
            throw failure;
        }

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

    @Override
    public void c() {
        this.a.p(this.b);
    }
}
