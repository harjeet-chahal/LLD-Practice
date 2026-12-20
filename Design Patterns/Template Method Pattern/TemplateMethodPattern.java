// base case defining the template method

abstract class ModelTrainer{
    // The template method - final so subclasses can't change the sequence
    public final void trainPipeline(String dataPath){
        loadData(dataPath);
        preprocessData();
        trainModel(); // subclass specific
        evaluateModel(); // subclass specific
        saveModel(); // subclass specific or default
    }

    protected void loadData(String path){
        System.out.println("[Common] Loading dataset from " + path);
        // eg: read csv, images, etc.
    }

    protected void preprocessData(){
        System.out.println("[Common] Splitting into train/test and normalizing");
    }

    protected abstract void trainModel();
    protected abstract void evaluateModel();

    // Provide a default save, but subclasses can overrideif needed
    protected void saveModel(){
        System.out.println("[Common] Saving model to disk as default format");
    }
}

// Concrete subclass : Neural Network

class NeuralNetworkTrainer extends ModelTrainer{
    @Override
    protected void trainModel(){
        System.out.println("[NeuralNet] Training NeuralNetwork for 100 epochs.");
        // pseudo-code: forward/backward passes, gradient descent..
    }

    @Override
    protected void evaluateModel(){
        System.out.println("[NeuralNet] Evaluate accuracy and loss on validation set");
    }

    @Override
    protected void saveModel(){
        System.out.println("[NeuralNet] Serializing Network weights to .h5 file");
    }
}

// Concrete subclass : Decision Tree
class DecisionTreeTrainer extends ModelTrainer{
    //Use the default preprocessData() (train/ test split + normalise)

    @Override 
    protected void trainModel(){
        System.out.println("[DecisionTree] Building decision tree with max_depth=5");
        // pseudo code : recursive splitting on features...
    }

    @Override
    protected void evaluateModel(){
        System.out.println("[DecisionTree] Computing classification report (precision/ recall)");
    }
    // use the default saveModel()
}

// Usage
public class TemplateMethodPattern{
    public static void main(String[] args){
        System.out.println("=== Neural Network Training ===");;
        ModelTrainer nnTrainer = new NeuralNetworkTrainer();
        nnTrainer.trainPipeline("data/images");

        System.out.println("\n=== Decision Tree Training ===");
        ModelTrainer dtTrainer = new DecisionTreeTrainer();
        dtTrainer.trainPipeline("data/iris.csv");
    }
}