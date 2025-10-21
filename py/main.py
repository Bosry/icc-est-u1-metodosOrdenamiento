from sortSelection import SortSelection


def main():
    numeros = [5, 2, 9, 1, 5, 6]
    print("Estudiante: Bryan Santos")
    print("Original: ", numeros)

    selection = SortSelection()
    selection.sort_ascendente(numeros)
    print("Ordenado Ascendente: ", numeros)

    selection.sort_descendente(numeros)
    print("Ordenado Descendente: ", numeros)



if __name__ == "__main__":
    main()
