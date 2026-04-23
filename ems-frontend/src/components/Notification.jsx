import { useEffect } from 'react';
import { useNotification } from '../contexts/NotificationContext';
import { 
  CheckCircleIcon, 
  ExclamationCircleIcon, 
  XMarkIcon // Correct icon name for Heroicons v2
} from '@heroicons/react/24/solid';

const Notification = () => {
  const { notification, hideNotification } = useNotification();

  useEffect(() => {
    if (notification.show) {
      const timer = setTimeout(() => {
        hideNotification();
      }, 5000);
      return () => clearTimeout(timer);
    }
  }, [notification.show, hideNotification]);

  if (!notification.show) return null;

  const bgColor = notification.type === 'success' ? 'bg-green-100' : 'bg-red-100';
  const textColor = notification.type === 'success' ? 'text-green-800' : 'text-red-800';
  const Icon = notification.type === 'success' ? CheckCircleIcon : ExclamationCircleIcon;

  return (
    <div className="fixed inset-x-0 top-4 flex items-center justify-center z-50 pointer-events-none">
      <div className={`${bgColor} ${textColor} rounded-lg shadow-lg p-4 max-w-sm w-full pointer-events-auto`}>
        <div className="flex items-start">
          <div className="flex-shrink-0">
            <Icon className="h-6 w-6" aria-hidden="true" />
          </div>
          <div className="ml-3">
            <p className="text-sm font-medium">{notification.message}</p>
          </div>
          <div className="ml-auto pl-3">
            <button
              type="button"
              onClick={hideNotification}
              className="inline-flex rounded-md focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500"
            >
              <span className="sr-only">Dismiss</span>
              <XMarkIcon className="h-5 w-5" aria-hidden="true" /> {/* Fixed icon name */}
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Notification;