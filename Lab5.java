import java.util.Random;
public class Lab5 {

// ---------- Normal Bubble Sort ----------
public static void bubbleSort(int[] arr) {
int n = arr.length;
int temp;
for (int i = 0; i < n - 1; i++) {
for (int j = 0; j < n - i - 1; j++) {
if (arr[j] > arr[j + 1]) {
temp = arr[j];
arr[j] = arr[j + 1];
arr[j + 1] = temp;
BubbleSwaps++;
}
}
}
}

// ---------- Optimized Bubble Sort ----------
public static void bubbleSortOptimized(int[] arr) {
int n = arr.length;
int temp;
boolean swapped;
for (int i = 0; i < n - 1; i++) {
swapped = false;
for (int j = 0; j < n - i - 1; j++) {
if (arr[j] > arr[j + 1]) {
temp = arr[j];
arr[j] = arr[j + 1];
arr[j + 1] = temp;
OptBubbleSwaps++;
swapped = true;
}
}
if (!swapped) break;
}
}

// ---------- Selection Sort ----------
public static void selectionSort(int[] arr) {
int n = arr.length;
for (int i = 0; i < n - 1; i++) {
int min = i;
for (int j = i + 1; j < n; j++) {
if (arr[j] < arr[min]) {
min = j;
}
}
int temp = arr[min];
arr[min] = arr[i];
arr[i] = temp;
SelectionSwaps++;
}
}

// ---------- Global Swap Counters ----------
static int BubbleSwaps = 0;
static int OptBubbleSwaps = 0;
static int SelectionSwaps = 0;

// ---------- Main ----------
public static void main(String[] args) {
Random rand = new Random();
int size = rand.nextInt(301) + 200; // size between 200–500
int[] arr = new int[size];

// Generate random array
for (int i = 0; i < size; i++) {
arr[i] = rand.nextInt(501); // range 0–500
}

System.out.println("Array size: " + size);

// Bubble Sort
int[] arr1 = arr.clone();
long start1 = System.currentTimeMillis();
bubbleSort(arr1);
long end1 = System.currentTimeMillis();
System.out.println("Bubble sort time: " + (end1 - start1) + " ms");
System.out.println("Bubble sort swaps: " + BubbleSwaps);

// Optimized Bubble Sort
int[] arr2 = arr.clone();
long start2 = System.currentTimeMillis();
bubbleSortOptimized(arr2);
long end2 = System.currentTimeMillis();
System.out.println("Optimized Bubble sort time: " + (end2 - start2) + " ms");
System.out.println("Optimized Bubble sort swaps: " + OptBubbleSwaps);

//
int[] arr3 = arr.clone();
long start3 = System.currentTimeMillis();
selectionSort(arr3);
long end3 = System.currentTimeMillis();
System.out.println("Selection sort time: " + (end3 - start3) + " ms");
System.out.println("Selection sort swaps: " + SelectionSwaps);
}
}