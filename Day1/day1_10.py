messageToStops = ["t", "n", "tidak", "no"]

while True:
    print("Hallo")
    message = input("Apakah mau lanjut (y/t)? ")
    if message.lower() in messageToStops:
        print("Program berhenti")
        break
