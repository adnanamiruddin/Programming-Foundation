character = input("Masukkan huruf: ")

vocals = ["a", "i", "u", "e", "o"]
if character.lower() in vocals:
    print("Vokal")
else:
    print("Konstanta")
