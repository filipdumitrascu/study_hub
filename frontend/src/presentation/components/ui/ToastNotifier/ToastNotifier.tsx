import { ToastContainer } from "react-toastify";
import 'react-toastify/dist/ReactToastify.css';

export const ToastNotifier = () => {
    return <ToastContainer
        position="top-left"
        autoClose={5000}
        hideProgressBar={false}
        newestOnTop={false}
        closeOnClick
        rtl={false}
        pauseOnFocusLoss
        draggable
        pauseOnHover
        theme="light"
        limit={1}
    />
};
