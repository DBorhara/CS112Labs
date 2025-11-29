package tree;

import edu.rutgers.cs112.BST.BSTNode;

/**
 * The Lanternflies class implements a binary search tree (BST) to manage Flower nodes. It provides
 * methods to add flowers based on their heat signatures and remove lanternflies using Hibbard
 * deletion.
 *
 * @author Ayla Muminovic
 * @author Christian Parra
 */
public class Lanternflies {

  private BSTNode<Flower> root;

  /**
   * Here you will create a flower node from a given heat signature. A flower node has the int
   * heatSignature and Bug type.
   *
   * <p>Then, you will insert the flower node into the BST based on the heat signature value.
   *
   * @param heatSignature
   */
  public void add(int heatSignature) {
    // WRITE YOUR CODE HERE
    Bug bugType = Bug.fromTemp(heatSignature);
    Flower newFlower = new Flower(heatSignature, bugType);
    BSTNode<Flower> newFlowerNode = new BSTNode<Flower>(newFlower);
    if (root == null) {
      root = newFlowerNode;
      return;
    }
    BSTNode<Flower> ptr = root;

    while (ptr != null) {
      if (heatSignature < ptr.getData().getHeatSignature()) {
        if (ptr.getLeft() == null) {
          ptr.setLeft(newFlowerNode);
        } else {
          ptr = ptr.getLeft();
        }
      }
      if (heatSignature > ptr.getData().getHeatSignature()) {
        if (ptr.getRight() == null) {
          ptr.setRight(newFlowerNode);
        } else {
          ptr = ptr.getRight();
        }
      }
      if (heatSignature == ptr.getData().getHeatSignature()) {
        return;
      }
    }
  }

  /**
   * This method is provided to you. This calls your remove() method to remove the given heat
   * signature, using Hibbard deletion for BSTs.
   *
   * @param heatSignature the heat signature value to be deleted.
   */
  public void remove(int heatSignature) {
    // DO NOT EDIT
    root = remove(root, heatSignature);
  }

  /**
   * Here you will delete the flower node that holds a specific heat signature.
   *
   * @param BSTNode<Flower> the current flower node being evaluated.
   * @param heatSignature the heat signature value to be deleted.
   * @return the updated root node.
   */
  public BSTNode<Flower> remove(BSTNode<Flower> curr, int heatSignature) {
    if (curr == null) {
      return null;
    }

    int currHeatSignature = curr.getData().getHeatSignature();
    if (currHeatSignature > heatSignature) {
      curr.setLeft(remove(curr.getLeft(), heatSignature));
    } else if (currHeatSignature < heatSignature) {
      curr.setRight(remove(curr.getRight(), heatSignature));
    } else {
      if (curr.getLeft() == null) {
        return curr.getRight();
      }
      if (curr.getRight() == null) {
        return curr.getLeft();
      }
      BSTNode<Flower> inOrderSucc = findMin(curr.getRight());
      BSTNode<Flower> temp = inOrderSucc;
      curr.setRight(remove(curr.getRight(), temp.getData().getHeatSignature()));
      temp.setLeft(curr.getLeft());
      temp.setRight(curr.getRight());
      return temp;
    }
    return curr;
  }

  /**
   * This method is provided for you. Helper method to find the minimum node of a tree
   *
   * @param BSTNode<Flower> the current flower node being evaluated.
   * @return minimum nude of a tree.
   */
  private BSTNode<Flower> findMin(BSTNode<Flower> curr) {
    // DO NOT EDIT
    while (curr != null && curr.getLeft() != null) {
      curr = curr.getLeft();
    }
    return curr;
  }

  /**
   * This method is provided for you, do not edit it.
   *
   * @return the root node of this BST.
   */
  public BSTNode<Flower> getRoot() {
    // DO NOT EDIT
    return root;
  }
}
