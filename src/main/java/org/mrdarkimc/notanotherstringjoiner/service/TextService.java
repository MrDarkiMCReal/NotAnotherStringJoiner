package org.mrdarkimc.notanotherstringjoiner.service;

import org.mrdarkimc.notanotherstringjoiner.texts.TextBlock;
import org.mrdarkimc.notanotherstringjoiner.utils.TextJoiner;

import java.util.List;

public class TextService {
    private TextBlock left;
    private TextBlock right;

    public TextService() {
    }

    public void setLeft(TextBlock left) {
        this.left = left;
    }

    public void setRight(TextBlock right) {
        this.right = right;
    }
//    public void transformLeft(){
//        left.transform();
//    }
//    public void transformRight(){
//        right.transform();
//    }

//    public TextBlock getLeft() {
//        return left;
//    }

//    public TextBlock getRight() {
//        return right;
//    }

    public List<String> join(){
        return TextJoiner.join(left,right);
    }
    public void showFormatLoaders(){

    }
}
