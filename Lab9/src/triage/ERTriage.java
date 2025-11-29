package triage;

/**
 * This class represents an Emergency Room Triage system using a min heap priority queue
 *
 * <p>You will be implementing the insert and deleteMin methods to manage Patients based on their
 * Glasgow Coma Scale (GCS) score. A lower GCS score indicates a more severe condition, and thus
 * higher priority for treatment.
 *
 * @author Alexandra Domanski
 * @author Christian Parra
 */
public class ERTriage {
  private Patient[] ER;
  private int totalPatients;
  private int SIZE = 10;

  /**
   * Constructor initalizes the ER Patient array which hold the heap and initalizes the number of
   * patients to 0.
   */
  public ERTriage() {
    ER = new Patient[SIZE];
    totalPatients = 0;
  }

  /**
   * Creates a Patient from the input data that is read in. Each Patient will have a name and a GCS
   * number. The Patient will be added to the min heap array structure, then swim() will be called
   * to ensure heap order is maintained.
   *
   * @param name the Patient name
   * @param GCS the Patients GCS value, which determines triage priority
   */
  public void insert(String name, int GCS) {
    if (totalPatients + 1 == ER.length) {
      resize();
    }

    Patient newPatient = new Patient(name, GCS);

    totalPatients++;
    ER[totalPatients] = newPatient;

    swim(totalPatients);
  }

  /**
   * Swim the current index as far up the heap as needed to maintain heap order.
   *
   * @param current the index of the Patient being added
   */
  private void swim(int current) {
    while (current > 1) {
      int parent = current / 2;
      if (ER[parent].compareTo(ER[current]) <= 0) {
        break;
      }
      exch(current, parent);
      current = parent;
    }
  }

  /**
   * Removes and returns the Patient with the lowest GCS score from the priority queue (index 1)
   * Replaces it with the last Patient in the heap and calls sink() to maintain heap order.
   *
   * @return the Patient object that was removed.
   */
  public Patient deleteMin() {
    if (totalPatients == 0) {
      return null;
    }

    Patient min = ER[1];
    
    ER[1]=ER[totalPatients];
    ER[totalPatients]=null;
    totalPatients--;

    if (totalPatients>0) {
    sink(1);  
    }

    return min;
  }

  /**
   * Sink the current index as far down the heap as needed to maintain heap order.
   *
   * @param current the index of the Patient being sinked
   */
  private void sink(int current) {
    while (2 * current <= totalPatients) {
      int leftChild = 2 * current;
      int rightChild = leftChild + 1;
      int child = leftChild;

      if (rightChild <= totalPatients && ER[rightChild].compareTo(ER[leftChild]) < 0) {
        child = rightChild;
      }

      if (ER[current].compareTo(ER[child]) <= 0) {
        break;
      }
      
      exch(current, child);
      current = child;
    }
  }

  /**** PROVIDED METHODS DO NOT ALTER ****/

  /** Given Method: resizes the min heap array structure by doubling the length. */
  private void resize() {
    // PROVIDED - DO NOT EDIT
    int capacity = 2 * ER.length;
    Patient[] temp = new Patient[capacity];
    for (int i = 1; i < ER.length; i++) {
      temp[i] = ER[i];
    }
    ER = temp;
  }

  /**
   * Given Method: exchanges the position of two Patients in the ER array by using their two
   * respective indices.
   *
   * @param Patient x index to be swapped with index y
   * @param Patient y index to be swapped with index x
   */
  private void exch(int x, int y) {
    // PROVIDED - DO NOT EDIT
    Patient tmp = ER[x];
    ER[x] = ER[y];
    ER[y] = tmp;
  }

  /**
   * Given Method: getter method which returns the ER array of Patients.
   *
   * @return array of Patients
   */
  public Patient[] getERArray() {
    return ER;
  }

  /**
   * Given Method: getter method returning the total number of Patients.
   *
   * @return int total number of Patients
   */
  public int getNumberOfPatients() {
    return totalPatients;
  }
}
