# # Buka file
# file = open("test.txt", "r")

# # Baca isi file
# content = file.read()

# # Tampilkan isi file
# print(content)

# # Tutup file
# file.close()

# ---
# Cara lebih singkat
# with open("text.txt", "r") as file:
#     content = file.read()
#     print(content)

# Buat file baru
# with open("data.txt", "w") as file:
#     file.write("Halo apa kabar\n")
#     file.write("Test 1 2 3\n")
# print("File berhasil dibuat")

# Append existing file
with open("data.txt", "a") as file:
    file.write("Baris ke-3\n")
    file.write("Baris ke-4\n")
print("File berhasil di-append")
