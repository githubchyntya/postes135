<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
xmlns:tools="http://schemas.android.com/tools"
android:layout_width="match_parent"
android:layout_height="match_parent"
android:background="#FFF4F8"
tools:context=".MainActivity">

<LinearLayout
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="vertical"
android:padding="20dp">

<!-- Judul -->
<TextView
android:id="@+id/tvJudul"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:text="Data Kewarganegaraan Indonesia"
android:textColor="#B22222"
android:textSize="22sp"
android:textStyle="bold"
android:gravity="center"
android:layout_marginBottom="16dp" />

<!-- Nama -->
<EditText
android:id="@+id/etNama"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Nama Lengkap"
android:backgroundTint="#B22222"
android:inputType="textPersonName"
android:layout_marginBottom="10dp" />

<!-- NIK -->
<EditText
android:id="@+id/etNIK"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="NIK"
android:backgroundTint="#B22222"
android:inputType="number"
android:maxLength="16"
android:layout_marginBottom="10dp" />

<!-- Kabupaten -->
<EditText
android:id="@+id/etKabupaten"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Kabupaten"
android:backgroundTint="#B22222"
android:layout_marginBottom="10dp" />

<!-- Kecamatan -->
<EditText
android:id="@+id/etKecamatan"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Kecamatan"
android:backgroundTint="#B22222"
android:layout_marginBottom="10dp" />

<!-- Desa -->
<EditText
android:id="@+id/etDesa"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Desa"
android:backgroundTint="#B22222"
android:layout_marginBottom="10dp" />

<!-- RT -->
<EditText
android:id="@+id/etRT"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="RT"
android:backgroundTint="#B22222"
android:inputType="number"
android:maxLength="3"
android:layout_marginBottom="10dp" />

<!-- RW -->
<EditText
android:id="@+id/etRW"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="RW"
android:backgroundTint="#B22222"
android:inputType="number"
android:maxLength="3"
android:layout_marginBottom="10dp" />

<!-- Jenis Kelamin -->
<TextView
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Jenis Kelamin:"
android:textColor="#B22222"
android:textStyle="bold"
android:layout_marginTop="10dp" />

<RadioGroup
android:id="@+id/rgGender"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:layout_marginBottom="10dp">

<RadioButton
android:id="@+id/rbLaki"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Laki-laki"
android:textColor="#000000" />

<RadioButton
android:id="@+id/rbPerempuan"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Perempuan"
android:textColor="#000000"
android:layout_marginStart="20dp" />
</RadioGroup>

<!-- Status Pernikahan -->
<TextView
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Status Pernikahan:"
android:textColor="#B22222"
android:textStyle="bold"
android:layout_marginTop="10dp" />

<RadioGroup
android:id="@+id/rgStatus"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:layout_marginBottom="20dp">

<RadioButton
android:id="@+id/rbBelum"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Belum Menikah"
android:textColor="#000000" />

<RadioButton
android:id="@+id/rbSudah"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Sudah Menikah"
android:textColor="#000000"
android:layout_marginStart="20dp" />
</RadioGroup>

<!-- Tombol Simpan & Reset -->
<LinearLayout
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:orientation="horizontal"
android:gravity="center">

<Button
android:id="@+id/btnSimpan"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Simpan Data"
android:backgroundTint="#CD5C5C"
android:textColor="#FFFFFF"
android:layout_marginEnd="10dp" />

<Button
android:id="@+id/btnReset"
android:layout_width="wrap_content"
android:layout_height="wrap_content"
android:text="Reset"
android:backgroundTint="#808080"
android:textColor="#FFFFFF" />
</LinearLayout>

<!-- Hasil -->
<TextView
android:id="@+id/tvHasil"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:text="Belum ada data warga yang tersimpan."
android:textColor="#444444"
android:textSize="16sp"
android:layout_marginTop="25dp"
android:background="#FFF0F5"
android:padding="12dp"
android:gravity="center" />
</LinearLayout>
</ScrollView>
