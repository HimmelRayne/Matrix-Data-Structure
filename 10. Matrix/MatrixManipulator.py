def get_valid_input(prompt):
    while True:
        try:
            value = int(input(prompt))
            return value
        except ValueError:
            print("Input tidak valid! Harap masukkan angka bulat.")

def create_matrix():
    print("\n--- Inisialisasi Matriks ---")
    rows = get_valid_input("Masukkan jumlah baris: ")
    cols = get_valid_input("Masukkan jumlah kolom: ")
    
    matrix = []
    print("Masukkan elemen matriks baris demi baris:")
    for i in range(rows):
        row = []
        for j in range(cols):
            val = get_valid_input(f"Elemen [{i}][{j}]: ")
            row.append(val)
        matrix.append(row)
    return matrix

def print_matrix(matrix):
    if not matrix:
        return
    print("\nHasil Matriks:")
    for row in matrix:
        print("\t".join(map(str, row)))
    print("-" * 20)

def sort_row_wise(matrix):
    return [sorted(row) for row in matrix]

def sort_col_wise(matrix):
    rows, cols = len(matrix), len(matrix[0])
    # Transpose, sort rows (which were columns), then transpose back
    transposed = [[matrix[i][j] for i in range(rows)] for j in range(cols)]
    sorted_transposed = [sorted(row) for row in transposed]
    return [[sorted_transposed[j][i] for j in range(cols)] for i in range(rows)]

def rotate_cw_1(matrix):
    if not matrix: return matrix
    res = [row[:] for row in matrix] # Copy matrix
    rows, cols = len(res), len(res[0])
    top, bottom, left, right = 0, rows - 1, 0, cols - 1
    
    while left < right and top < bottom:
        prev = res[top + 1][left]
        for i in range(left, right + 1):
            res[top][i], prev = prev, res[top][i]
        top += 1
        for i in range(top, bottom + 1):
            res[i][right], prev = prev, res[i][right]
        right -= 1
        for i in range(right, left - 1, -1):
            res[bottom][i], prev = prev, res[bottom][i]
        bottom -= 1
        for i in range(bottom, top - 1, -1):
            res[i][left], prev = prev, res[i][left]
        left += 1
    return res

def rotate_ccw_1(matrix):
    if not matrix: return matrix
    res = [row[:] for row in matrix]
    rows, cols = len(res), len(res[0])
    top, bottom, left, right = 0, rows - 1, 0, cols - 1
    
    while left < right and top < bottom:
        prev = res[top][left + 1]
        for i in range(top, bottom + 1):
            res[i][left], prev = prev, res[i][left]
        left += 1
        for i in range(left, right + 1):
            res[bottom][i], prev = prev, res[bottom][i]
        bottom -= 1
        for i in range(bottom, top - 1, -1):
            res[i][right], prev = prev, res[i][right]
        right -= 1
        for i in range(right, left - 1, -1):
            res[top][i], prev = prev, res[top][i]
        top += 1
    return res

def rotate_90(matrix):
    # Transpose lalu reverse elemen di tiap baris
    rows, cols = len(matrix), len(matrix[0])
    res = [[matrix[i][j] for i in range(rows)] for j in range(cols)]
    for row in res:
        row.reverse()
    return res

def rotate_180(matrix):
    rows, cols = len(matrix), len(matrix[0])
    res = [[0]*cols for _ in range(rows)]
    for i in range(rows):
        for j in range(cols):
            res[rows - 1 - i][cols - 1 - j] = matrix[i][j]
    return res

def traverse_row(matrix):
    print("\nRow-wise Traversal:")
    for row in matrix:
        for val in row:
            print(val, end=" ")
    print()

def traverse_col(matrix):
    print("\nColumn-wise Traversal:")
    rows, cols = len(matrix), len(matrix[0])
    for j in range(cols):
        for i in range(rows):
            print(matrix[i][j], end=" ")
    print()

def spiral_print(matrix):
    print("\nSpiral Print:")
    if not matrix: return
    top, bottom = 0, len(matrix) - 1
    left, right = 0, len(matrix[0]) - 1
    
    while top <= bottom and left <= right:
        for i in range(left, right + 1):
            print(matrix[top][i], end=" ")
        top += 1
        for i in range(top, bottom + 1):
            print(matrix[i][right], end=" ")
        right -= 1
        if top <= bottom:
            for i in range(right, left - 1, -1):
                print(matrix[bottom][i], end=" ")
            bottom -= 1
        if left <= right:
            for i in range(bottom, top - 1, -1):
                print(matrix[i][left], end=" ")
            left += 1
    print()

def transpose(matrix):
    rows, cols = len(matrix), len(matrix[0])
    return [[matrix[i][j] for i in range(rows)] for j in range(cols)]

def main():
    matrix = create_matrix()
    
    while True:
        print("\n" + "="*30)
        print("       MENU MATRIKS")
        print("="*30)
        print("1. Sorting Matrix")
        print("   a. Row-wise\n   b. Column-wise")
        print("2. Rotate Matrix")
        print("   a. Clockwise by 1\n   b. Counter-Clockwise by 1")
        print("   c. 90 degrees\n   d. 180 degrees")
        print("3. Matrix Traversal")
        print("   a. Row-wise\n   b. Column-wise")
        print("4. Print matrix in spiral form")
        print("5. Transpose matrix")
        print("6. Quit")
        
        choice = input("\nPilih menu (misal: 1a, 2c, 5, 6): ").strip().lower()
        
        if choice == '1a':
            matrix = sort_row_wise(matrix)
            print_matrix(matrix)
        elif choice == '1b':
            matrix = sort_col_wise(matrix)
            print_matrix(matrix)
        elif choice == '2a':
            matrix = rotate_cw_1(matrix)
            print_matrix(matrix)
        elif choice == '2b':
            matrix = rotate_ccw_1(matrix)
            print_matrix(matrix)
        elif choice == '2c':
            matrix = rotate_90(matrix)
            print_matrix(matrix)
        elif choice == '2d':
            matrix = rotate_180(matrix)
            print_matrix(matrix)
        elif choice == '3a':
            traverse_row(matrix)
        elif choice == '3b':
            traverse_col(matrix)
        elif choice == '4':
            spiral_print(matrix)
        elif choice == '5':
            matrix = transpose(matrix)
            print_matrix(matrix)
        elif choice == '6':
            print("Keluar dari program. Sampai jumpa!")
            break
        else:
            print("Pilihan tidak valid, coba lagi.")

if __name__ == "__main__":
    main()