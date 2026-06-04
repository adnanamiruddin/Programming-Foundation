applicants = [
    "Rina",
    "Budi",
    "Andi",
    "Sari",
]

existing_loans = [
    "Budi",
    "Budi",
    "Sari",
]

# for apl in applicants:
#     if apl in existing_loans:
#         print(f"{apl} punya existing loans")
#     else:
#         print(f"{apl} tidak punya existing loans")

for apl in applicants:
    isHasExistingLoans = False
    for exl in existing_loans:
        if apl == exl:
            isHasExistingLoans = True
            break

    if isHasExistingLoans:
        print(f"{apl} (punya existing loan) --> Manual Review")
    else:
        print(f"{apl} (tidak punya existing loan) --> Normal")
